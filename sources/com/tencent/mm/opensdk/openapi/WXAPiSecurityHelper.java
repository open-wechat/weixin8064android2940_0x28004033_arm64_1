package com.tencent.mm.opensdk.openapi;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.opensdk.utils.Log;
import com.tencent.mm.opensdk.utils.d;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
class WXAPiSecurityHelper {
    private static final int MAX_STORE_KEY = 100;
    private static final int MAX_STORE_VALUE = 2048;
    private static final String SECURITY_KEY_TIMESTAMP_SECOND = "security_key_timestamp_second";
    private static final String STORE_VALUE_DATA = "security_key_resp";
    private static final String TAG = "MicroMsg.SDK.WXAPiSecurityHelper";
    private final Context context;
    private final CopyOnWriteArraySet<String> overtimeSyncReqSet = new CopyOnWriteArraySet<>();

    /* renamed from: sp, reason: collision with root package name */
    private final SharedPreferences f68178sp;

    /* loaded from: classes9.dex */
    public static class CheckRuleResult {
        public static final int NoPass = 2;
        public static final int Pass = 1;
        public static final int Unknown = 0;

        private CheckRuleResult() {
        }
    }

    /* loaded from: classes9.dex */
    public static class ExtraSecurityCheckRes {
        public static final int Directly_NoPass = 1;
        public static final int Directly_Pass = 0;
        public static final int Need_Deep_Check = 2;
    }

    public interface IHttpCheckCallback {
        void onHttpCheckFinish(PromiseShareRule promiseShareRule);
    }

    /* loaded from: classes9.dex */
    public interface ISecurityCheck {
        void onCheckFinish(boolean z16);
    }

    public interface ISecuritySyncCheck {
        void onSyncCheckFinish(boolean z16);
    }

    public static class PassContext {
        String appid;
        String inputUrl;
        PromiseShareRule localRule;
        String reqSessionId;
        String version;

        private PassContext() {
            this.reqSessionId = "";
            this.appid = "";
            this.inputUrl = "";
            this.version = "";
            this.localRule = new PromiseShareRule();
        }
    }

    public static class PromiseShareRule {
        String appidInRule;
        String buffer;
        public long nextRequestIntervalSecond;
        String orgJsonData;
        String reqAppid;
        int state;
        List<UrlRule> urlRuleList;
        long userWaitTimeMs;

        private PromiseShareRule() {
            this.orgJsonData = "";
            this.reqAppid = "";
            this.appidInRule = "";
            this.urlRuleList = new ArrayList();
            this.buffer = "";
        }

        public long getLegalReqInterval() {
            long j16 = this.nextRequestIntervalSecond;
            if (j16 <= 0 || j16 >= 86400) {
                j16 = 3600;
            }
            Log.d(WXAPiSecurityHelper.TAG, "getLegalReqInterval = ".concat(String.valueOf(j16)));
            return j16;
        }

        public long getLegalUserWaitTime() {
            long j16 = this.userWaitTimeMs;
            if (j16 <= 100 || j16 >= 60000) {
                j16 = 5000;
            }
            Log.d(WXAPiSecurityHelper.TAG, "getLegalUserWaitTime = ".concat(String.valueOf(j16)));
            return j16;
        }
    }

    /* loaded from: classes9.dex */
    public static class RuleState {
        public static final int InRule = 1;
        public static final int None = 0;
        public static final int NotInRule = 2;

        private RuleState() {
        }
    }

    public static class UrlRule {
        String host;
        List<String> mustQueryKey;

        private UrlRule() {
            this.host = "";
            this.mustQueryKey = new ArrayList();
        }
    }

    public static class WXSecurityData {
        String appid;
        long lastStoreTimeStampSecond;
        String respDataJson;

        private WXSecurityData() {
            this.appid = "";
            this.respDataJson = "";
        }

        public boolean isBasicParamsAllowed() {
            long j16 = this.lastStoreTimeStampSecond;
            return ((j16 > 0L ? 1 : (j16 == 0L ? 0 : -1)) > 0 && (j16 > (System.currentTimeMillis() / 1000) ? 1 : (j16 == (System.currentTimeMillis() / 1000) ? 0 : -1)) < 0) && (d.b(this.appid) ^ true) && (d.b(this.respDataJson) ^ true);
        }
    }

    public WXAPiSecurityHelper(Context context) {
        this.context = context;
        this.f68178sp = context.getSharedPreferences("__wx_opensdk_sp__", 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int checkRuleCanPass(String str, PromiseShareRule promiseShareRule) {
        String str2;
        Log.d(TAG, "checkRuleCanPass, start check!");
        if (promiseShareRule.orgJsonData.length() > 2048) {
            Log.w(TAG, "response json is too long!");
            return 0;
        }
        int i16 = promiseShareRule.state;
        if (i16 == 2) {
            str2 = "checkRuleCanPass, not in rule";
        } else {
            if (i16 != 1 || !promiseShareRule.appidInRule.equals(promiseShareRule.reqAppid)) {
                Log.d(TAG, "checkRuleCanPass, unknown");
                return 0;
            }
            if (promiseShareRule.urlRuleList.size() == 0) {
                str2 = "checkRuleCanPass, urlRuleList empty!";
            } else {
                boolean zCheckUrlParametersLegal = checkUrlParametersLegal(str, promiseShareRule);
                Log.d(TAG, "checkRuleCanPass, urlCheckResult = ".concat(String.valueOf(zCheckUrlParametersLegal)));
                if (!zCheckUrlParametersLegal) {
                    Log.d(TAG, "checkRuleCanPass, no pass");
                    return 2;
                }
                str2 = "checkRuleCanPass, pass";
            }
        }
        Log.d(TAG, str2);
        return 1;
    }

    private boolean checkUrlParametersLegal(String str, PromiseShareRule promiseShareRule) {
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        if (d.b(host)) {
            Log.i(TAG, "checkUrlParameters, host empty!");
            return false;
        }
        for (int i16 = 0; i16 < promiseShareRule.urlRuleList.size(); i16++) {
            UrlRule urlRule = promiseShareRule.urlRuleList.get(i16);
            if (host.equals(urlRule.host)) {
                int i17 = 0;
                for (int i18 = 0; i18 < urlRule.mustQueryKey.size(); i18++) {
                    try {
                        String str2 = urlRule.mustQueryKey.get(i18);
                        Log.d(TAG, "checkRuleCanPass, key = ".concat(String.valueOf(str2)));
                        if (!d.b(uri.getQueryParameter(str2))) {
                            i17++;
                        }
                    } catch (Exception e16) {
                        Log.e(TAG, "checkRuleCanPass, parse fail, e = %s" + e16.getMessage());
                    }
                }
                boolean z16 = i17 == urlRule.mustQueryKey.size();
                Log.d(TAG, "checkRuleCanPass, rule.host = " + urlRule.host + ", queryOk = " + z16);
                return z16;
            }
        }
        return false;
    }

    private void doRequest(final PassContext passContext, final IHttpCheckCallback iHttpCheckCallback) {
        d.b().submit(new Runnable() { // from class: com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.6
            @Override // java.lang.Runnable
            public void run() throws JSONException, IOException {
                WXAPiSecurityHelper wXAPiSecurityHelper = WXAPiSecurityHelper.this;
                PassContext passContext2 = passContext;
                iHttpCheckCallback.onHttpCheckFinish(WXAPiSecurityHelper.this.convert2ShareRule(passContext.appid, wXAPiSecurityHelper.postHttpRequest(passContext2.appid, passContext2.version, passContext2.localRule.buffer).toString()));
            }
        });
    }

    private void doRequestAsync(PassContext passContext) {
        Log.d(TAG, "doRequestAsync");
        doRequest(passContext, new IHttpCheckCallback() { // from class: com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.3
            @Override // com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.IHttpCheckCallback
            public void onHttpCheckFinish(PromiseShareRule promiseShareRule) throws JSONException {
                WXAPiSecurityHelper.this.storeIfNecessary(promiseShareRule);
            }
        });
    }

    private void doRequestSync(final PassContext passContext, final ISecuritySyncCheck iSecuritySyncCheck) {
        Log.i(TAG, "requestId = " + passContext.reqSessionId);
        final Timer timer = new Timer(passContext.reqSessionId);
        timer.schedule(new TimerTask() { // from class: com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Log.i(WXAPiSecurityHelper.TAG, "sync request overtime, requestId = " + passContext.reqSessionId);
                WXAPiSecurityHelper.this.overtimeSyncReqSet.add(passContext.reqSessionId);
                ISecuritySyncCheck iSecuritySyncCheck2 = iSecuritySyncCheck;
                if (iSecuritySyncCheck2 != null) {
                    iSecuritySyncCheck2.onSyncCheckFinish(true);
                }
            }
        }, passContext.localRule.getLegalUserWaitTime());
        doRequest(passContext, new IHttpCheckCallback() { // from class: com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.5
            @Override // com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.IHttpCheckCallback
            public void onHttpCheckFinish(PromiseShareRule promiseShareRule) throws JSONException {
                ISecuritySyncCheck iSecuritySyncCheck2;
                timer.cancel();
                if (WXAPiSecurityHelper.this.overtimeSyncReqSet.contains(passContext.reqSessionId)) {
                    WXAPiSecurityHelper.this.overtimeSyncReqSet.remove(passContext.reqSessionId);
                } else if (iSecuritySyncCheck != null) {
                    int iCheckRuleCanPass = WXAPiSecurityHelper.this.checkRuleCanPass(passContext.inputUrl, promiseShareRule);
                    boolean z16 = true;
                    if (iCheckRuleCanPass == 1) {
                        iSecuritySyncCheck2 = iSecuritySyncCheck;
                    } else {
                        if (iCheckRuleCanPass == 2) {
                            iSecuritySyncCheck2 = iSecuritySyncCheck;
                        } else {
                            int iCheckRuleCanPass2 = WXAPiSecurityHelper.this.checkRuleCanPass(passContext.inputUrl, WXAPiSecurityHelper.this.convert2ShareRule(passContext.appid, WXAPiSecurityHelper.this.getStoredData(passContext.appid).respDataJson));
                            ISecuritySyncCheck iSecuritySyncCheck3 = iSecuritySyncCheck;
                            if (iCheckRuleCanPass2 != 2) {
                                iSecuritySyncCheck2 = iSecuritySyncCheck3;
                            } else {
                                iSecuritySyncCheck2 = iSecuritySyncCheck3;
                            }
                        }
                        z16 = false;
                    }
                    iSecuritySyncCheck2.onSyncCheckFinish(z16);
                }
                WXAPiSecurityHelper.this.storeIfNecessary(promiseShareRule);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void extraSecurityCheckDoCallback(final ISecurityCheck iSecurityCheck, final boolean z16) {
        if (iSecurityCheck != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.2
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(WXAPiSecurityHelper.TAG, "has got result, callback on Main Thread.");
                    iSecurityCheck.onCheckFinish(z16);
                }
            });
        }
    }

    private String getStoreKey(String str) {
        return "security_key_appid_".concat(String.valueOf(str));
    }

    private void storeCheckResp(String str, PromiseShareRule promiseShareRule) throws JSONException {
        String strCookStoreJson = cookStoreJson(str, promiseShareRule);
        Log.d(TAG, "cookStoreJson = ".concat(String.valueOf(strCookStoreJson)));
        if (d.b(strCookStoreJson)) {
            Log.w(TAG, "cookStoreJson get null!");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(SECURITY_KEY_TIMESTAMP_SECOND, System.currentTimeMillis() / 1000);
            jSONObject.put(STORE_VALUE_DATA, strCookStoreJson);
            commitSp(str, jSONObject.toString());
        } catch (Exception e16) {
            Log.e(TAG, "storeCheckResp fail, ex = " + e16.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeIfNecessary(PromiseShareRule promiseShareRule) throws JSONException {
        String str;
        Log.d(TAG, "storeIfNecessary");
        if (d.b(promiseShareRule.reqAppid) || promiseShareRule.reqAppid.length() > 100) {
            str = "store fail! reqAppid illegal!";
        } else {
            if (!d.b(promiseShareRule.orgJsonData) && promiseShareRule.orgJsonData.length() <= 2048) {
                if (promiseShareRule.state == 1 && promiseShareRule.reqAppid.equals(promiseShareRule.appidInRule)) {
                    Log.d(TAG, "storeIfNecessary, in rule");
                    storeCheckResp(promiseShareRule.reqAppid, promiseShareRule);
                }
                if (promiseShareRule.state == 2) {
                    Log.d(TAG, "storeIfNecessary, not rule");
                    storeCheckResp(promiseShareRule.reqAppid, promiseShareRule);
                    return;
                }
                return;
            }
            str = "store fail! response json illegal!";
        }
        Log.i(TAG, str);
    }

    public void commitSp(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f68178sp.edit();
        editorEdit.putString(getStoreKey(str), str2);
        editorEdit.commit();
    }

    public PromiseShareRule convert2ShareRule(String str, String str2) throws JSONException {
        PromiseShareRule promiseShareRule = new PromiseShareRule();
        promiseShareRule.reqAppid = str;
        promiseShareRule.orgJsonData = str2;
        if (d.b(str2)) {
            Log.d(TAG, "convert2ShareRule: jsonRespData is empty");
            return promiseShareRule;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            promiseShareRule.state = jSONObject.optInt("state", 0);
            promiseShareRule.appidInRule = jSONObject.optString("appid_rule", "");
            promiseShareRule.userWaitTimeMs = jSONObject.optLong("wait_time", 0L);
            promiseShareRule.nextRequestIntervalSecond = jSONObject.optLong("interval", 0L);
            promiseShareRule.buffer = jSONObject.optString("buffer", "");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rules");
            if (jSONArrayOptJSONArray != null) {
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i16);
                    UrlRule urlRule = new UrlRule();
                    urlRule.host = jSONObject2.optString("host");
                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("querys");
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i17 = 0; i17 < jSONArrayOptJSONArray2.length(); i17++) {
                            if (!d.b(jSONArrayOptJSONArray2.optString(i17, ""))) {
                                urlRule.mustQueryKey.add(jSONArrayOptJSONArray2.optString(i17, ""));
                            }
                        }
                    }
                    promiseShareRule.urlRuleList.add(urlRule);
                }
            }
        } catch (Exception e16) {
            Log.e(TAG, "coverJson2ShareRule fail, ex = " + e16.getMessage());
        }
        return promiseShareRule;
    }

    public String cookStoreJson(String str, PromiseShareRule promiseShareRule) throws JSONException {
        if (promiseShareRule != null && !d.b(str)) {
            try {
                int i16 = promiseShareRule.state;
                if (i16 != 2) {
                    return i16 == 1 ? covertShareRule2Json(promiseShareRule) : "";
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("state", promiseShareRule.state);
                jSONObject.put("interval", promiseShareRule.getLegalReqInterval());
                jSONObject.put("buffer", promiseShareRule.buffer.length() > 64 ? "" : promiseShareRule.buffer);
                return jSONObject.toString();
            } catch (Exception e16) {
                Log.e(TAG, "storeCheckResp fail, ex = " + e16.getMessage());
            }
        }
        return "";
    }

    public String covertShareRule2Json(PromiseShareRule promiseShareRule) throws JSONException {
        if (promiseShareRule == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", promiseShareRule.state);
            jSONObject.put("appid_rule", promiseShareRule.appidInRule);
            jSONObject.put("wait_time", promiseShareRule.userWaitTimeMs);
            jSONObject.put("interval", promiseShareRule.nextRequestIntervalSecond);
            jSONObject.put("buffer", promiseShareRule.buffer.length() > 64 ? "" : promiseShareRule.buffer);
            JSONArray jSONArray = new JSONArray();
            for (UrlRule urlRule : promiseShareRule.urlRuleList) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("host", urlRule.host);
                jSONObject2.put("querys", new JSONArray((Collection) urlRule.mustQueryKey));
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("rules", jSONArray);
            return jSONObject.toString();
        } catch (Exception e16) {
            Log.e(TAG, "covertShareRule2Json fail, ex = " + e16.getMessage());
            return "";
        }
    }

    public int doExtraSecurityCheck(String str, String str2, String str3, final ISecurityCheck iSecurityCheck) {
        Log.i(TAG, "doExtraSecurityCheck: start!");
        if (d.b(str) || d.b(str3)) {
            Log.e(TAG, "doExtraSecurityCheck: appid or inputurl is empty!");
            return 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        PassContext passContext = new PassContext();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(jCurrentTimeMillis);
        sb6.append(new Random().nextInt(9999));
        passContext.reqSessionId = String.format("%s", sb6.toString());
        passContext.appid = str;
        passContext.inputUrl = str3;
        passContext.version = str2;
        WXSecurityData storedData = getStoredData(str);
        if (this.context.getPackageManager().checkPermission("android.permission.INTERNET", this.context.getPackageName()) != 0) {
            Log.w(TAG, "doExtraSecurityCheck: No Internet permission!");
            return 0;
        }
        if (!storedData.isBasicParamsAllowed()) {
            Log.d(TAG, "doExtraSecurityCheck: local data illegal!");
            doRequestAsync(passContext);
            return 0;
        }
        PromiseShareRule promiseShareRuleConvert2ShareRule = convert2ShareRule(passContext.appid, storedData.respDataJson);
        passContext.localRule = promiseShareRuleConvert2ShareRule;
        boolean z16 = (storedData.lastStoreTimeStampSecond + promiseShareRuleConvert2ShareRule.getLegalReqInterval()) * 1000 < System.currentTimeMillis();
        Log.d(TAG, "doExtraSecurityCheck: needDoNextReq: " + z16 + ", last req time stamp:" + storedData.lastStoreTimeStampSecond);
        if (!z16) {
            int iCheckRuleCanPass = checkRuleCanPass(passContext.inputUrl, passContext.localRule);
            Log.d(TAG, "doExtraSecurityCheck: no needDoNextReq, read local rule: ".concat(String.valueOf(iCheckRuleCanPass)));
            return iCheckRuleCanPass == 2 ? 1 : 0;
        }
        Log.d(TAG, "doExtraSecurityCheck: needDoNextReq, state: " + passContext.localRule.state);
        if (passContext.localRule.state != 1) {
            doRequestAsync(passContext);
            return 0;
        }
        doRequestSync(passContext, new ISecuritySyncCheck() { // from class: com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.1
            @Override // com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.ISecuritySyncCheck
            public void onSyncCheckFinish(boolean z17) {
                WXAPiSecurityHelper.this.extraSecurityCheckDoCallback(iSecurityCheck, z17);
            }
        });
        return 2;
    }

    public String extractMayNeedDoSecurityCheckUrl(String str, BaseReq baseReq) {
        if (baseReq.getType() != 2) {
            return "";
        }
        SendMessageToWX.Req req = (SendMessageToWX.Req) baseReq;
        if (req.message.getType() != 5) {
            return "";
        }
        WXWebpageObject wXWebpageObject = (WXWebpageObject) req.message.mediaObject;
        if (d.b(wXWebpageObject.webpageUrl)) {
            Log.i(TAG, "webpageUrl empty, don't need check.");
            return "";
        }
        Log.i(TAG, "need check.");
        return wXWebpageObject.webpageUrl;
    }

    public String getLocalStoredJson(String str) {
        return getStoredData(str).respDataJson;
    }

    public WXSecurityData getStoredData(String str) {
        String str2;
        WXSecurityData wXSecurityData = new WXSecurityData();
        Log.d(TAG, "getStoredData, appid = ".concat(String.valueOf(str)));
        try {
            if (this.f68178sp.contains(getStoreKey(str))) {
                JSONObject jSONObject = new JSONObject(this.f68178sp.getString(getStoreKey(str), ""));
                long jOptLong = jSONObject.optLong(SECURITY_KEY_TIMESTAMP_SECOND);
                String strOptString = jSONObject.optString(STORE_VALUE_DATA);
                wXSecurityData.appid = str;
                wXSecurityData.lastStoreTimeStampSecond = jOptLong;
                wXSecurityData.respDataJson = strOptString;
                str2 = "getStoredData, Ok, appid = " + str + "timeStampSecond: " + wXSecurityData.lastStoreTimeStampSecond;
            } else {
                str2 = "getStoredData, fail, not exist!";
            }
            Log.d(TAG, str2);
        } catch (Exception e16) {
            Log.e(TAG, "getStoredData fail, ex = " + e16.getMessage());
        }
        return wXSecurityData;
    }

    public StringBuffer postHttpRequest(String str, String str2, String str3) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            String strEncode = URLEncoder.encode(str, rv.f32703b);
            String strEncode2 = URLEncoder.encode(str3, rv.f32703b);
            String str4 = String.format("https://mp.weixin.qq.com/publicpoc/opensdkconf?action=GetShareConf&appid=%s&sdkVersion=%s&buffer=%s", strEncode, str2, strEncode2);
            Log.d(TAG, "request http, url = " + str4 + ", appid = " + strEncode + ", version = " + str2 + ", buffer = " + strEncode2);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
            httpURLConnection.setConnectTimeout(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
            httpURLConnection.setReadTimeout(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            Log.i(TAG, "http respCode = ".concat(String.valueOf(responseCode)));
            if (responseCode == 200) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    stringBuffer.append(line);
                }
                Log.d(TAG, "http response = ".concat(String.valueOf(stringBuffer)));
                bufferedReader.close();
            }
            httpURLConnection.disconnect();
        } catch (Exception e16) {
            Log.e(TAG, "http request fail, ex = " + e16.getMessage());
        }
        return stringBuffer;
    }
}
