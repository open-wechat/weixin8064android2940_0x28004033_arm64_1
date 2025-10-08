package com.tencent.midas.jsbridge;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.Toast;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.common.Scopes;
import com.tencent.map.tools.net.NetUtil;
import com.tencent.mapsdk.internal.ep;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.midas.api.APMidasResponse;
import com.tencent.midas.api.request.APMidasBaseRequest;
import com.tencent.midas.api.request.APMidasGameRequest;
import com.tencent.midas.api.request.APMidasGoodsRequest;
import com.tencent.midas.api.request.APMidasMonthRequest;
import com.tencent.midas.api.request.APMidasSubscribeRequest;
import com.tencent.midas.comm.APLog;
import com.tencent.midas.control.APMidasPayHelper;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.midas.data.APPluginDataInterface;
import com.tencent.midas.data.APPluginReportManager;
import com.tencent.midas.plugin.APPluginUtils;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import kb.a;
import kb.b;

/* loaded from: classes15.dex */
public class APWebJSBridgeActivity extends HellActivity {
    private static final String KEY_REQUEST = "key_request";
    private static final String KEY_TYPE = "key_pure_h5_pay";
    private static final String TAG = "APWebJSBridgeActivity";
    private static final String VALUE_PURE_H5 = "value_pure_h5_pay";
    private static final String WEB_URL_POST = "/index.html";
    private static final String WEB_URL_PRE = "https://youxi.vip.qq.com/m/act/";
    private byte _hellAccFlag_;
    private IAPWebPage webPage = null;

    private String constructUrl() {
        String discountUrl;
        if (TextUtils.isEmpty(APPluginDataInterface.singleton().getDiscountUrl())) {
            discountUrl = WEB_URL_PRE + APPluginDataInterface.singleton().getOfferId() + WEB_URL_POST;
            this.webPage.initHead(this, b.c(discountUrl, APWebProtocol.URL_KEY_HEAD_CONTROL), b.c(discountUrl, APWebProtocol.URL_KEY_HEAD_TITLE));
            this.webPage.updateWebViewSize(discountUrl);
        } else {
            discountUrl = APPluginDataInterface.singleton().getDiscountUrl();
            this.webPage.initHead(this, b.c(discountUrl, APWebProtocol.URL_KEY_HEAD_CONTROL), b.c(discountUrl, APWebProtocol.URL_KEY_HEAD_TITLE));
            this.webPage.updateWebViewSize(APPluginDataInterface.singleton().getDiscountUrl());
        }
        APLog.e("constructUrl", discountUrl);
        HashMap map = new HashMap();
        map.put("offerId", APPluginDataInterface.singleton().getOfferId());
        map.put("openId", APPluginDataInterface.singleton().getOpenId());
        map.put("openKey", APPluginDataInterface.singleton().getOpenKey());
        map.put("sessionId", APPluginDataInterface.singleton().getSessionId());
        map.put("sessionType", APPluginDataInterface.singleton().getSessionType());
        map.put("pf", APPluginDataInterface.singleton().getPf());
        map.put("pfKey", APPluginDataInterface.singleton().getPfKey());
        map.put("zoneId", APPluginDataInterface.singleton().getZoneId());
        if (!discountUrl.contains("?")) {
            discountUrl = discountUrl.concat("?");
        } else if (!discountUrl.endsWith("?")) {
            discountUrl = discountUrl.concat("&");
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(discountUrl);
        StringBuffer stringBuffer = new StringBuffer();
        try {
            for (Map.Entry entry : map.entrySet()) {
                stringBuffer.append((String) entry.getKey());
                stringBuffer.append("=");
                stringBuffer.append((String) entry.getValue());
                stringBuffer.append("&");
            }
            if (!TextUtils.isEmpty(stringBuffer)) {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
        } catch (Exception unused) {
        }
        sb6.append(stringBuffer.toString());
        String string = sb6.toString();
        APLog.i("constructUrl", string);
        return string;
    }

    private String getPureH5PayURLParameters(APMidasBaseRequest aPMidasBaseRequest) throws IOException {
        HashMap map = new HashMap();
        map.put("m", "buy");
        map.put(ep.f30813t, "v3");
        map.put("appid", aPMidasBaseRequest.offerId);
        map.put("pf", aPMidasBaseRequest.f34553pf);
        map.put("n", aPMidasBaseRequest.saveValue);
        map.put("sessionid", aPMidasBaseRequest.sessionId);
        map.put("sessiontype", aPMidasBaseRequest.sessionType);
        map.put(Scopes.OPEN_ID, aPMidasBaseRequest.openId);
        map.put("openkey", aPMidasBaseRequest.openKey);
        map.put("zoneid", aPMidasBaseRequest.zoneId);
        map.put("sdktype", Platform.ANDROID);
        String midasCoreVersionName = APPluginUtils.getMidasCoreVersionName(this);
        APLog.d(TAG, "app_version = " + midasCoreVersionName);
        map.put("appversion", midasCoreVersionName);
        map.put("request_from", NetUtil.STR_UserAgent);
        map.put("is_android_sdk_error_version", "1");
        map.put("android_sdk_reserve", aPMidasBaseRequest.reserv);
        map.put("android_sdk_mpinfo_discountType", aPMidasBaseRequest.mpInfo.discountType);
        map.put("android_sdk_mpinfo_discountUrl", aPMidasBaseRequest.mpInfo.discountUrl);
        map.put("android_sdk_mpinfo_discoutId", aPMidasBaseRequest.mpInfo.discoutId);
        map.put("android_sdk_mpinfo_drmInfo", aPMidasBaseRequest.mpInfo.drmInfo);
        map.put("android_sdk_mpinfo_extras", aPMidasBaseRequest.mpInfo.extras);
        map.put("android_sdk_mpinfo_payChannel", aPMidasBaseRequest.mpInfo.payChannel);
        map.put("android_sdk_extendInfo_unit", aPMidasBaseRequest.extendInfo.unit);
        map.put("android_sdk_extendInfo_isShowListOtherNum", String.valueOf(aPMidasBaseRequest.extendInfo.isShowListOtherNum));
        map.put("android_sdk_extendInfo_isShowNum", String.valueOf(aPMidasBaseRequest.extendInfo.isShowNum));
        if (aPMidasBaseRequest instanceof APMidasGameRequest) {
            if ("hy_gameid".equals(aPMidasBaseRequest.sessionId) && "wc_actoken".equals(aPMidasBaseRequest.sessionType)) {
                map.put("c", "wechat_game");
            } else if ("itopid".equals(aPMidasBaseRequest.sessionId)) {
                map.put("c", "itop_game");
            } else {
                map.put("c", "game");
            }
            if (!TextUtils.isEmpty(aPMidasBaseRequest.saveValue)) {
                map.put("as", "1");
            }
        } else if (aPMidasBaseRequest instanceof APMidasGoodsRequest) {
            APMidasGoodsRequest aPMidasGoodsRequest = (APMidasGoodsRequest) aPMidasBaseRequest;
            map.put("c", "goods");
            if (aPMidasGoodsRequest.tokenType == 1) {
                map.put("params", URLEncoder.encode(aPMidasGoodsRequest.goodsTokenUrl));
            } else {
                map.put("productid", aPMidasGoodsRequest.prodcutId);
            }
        } else if (aPMidasBaseRequest instanceof APMidasSubscribeRequest) {
            APMidasSubscribeRequest aPMidasSubscribeRequest = (APMidasSubscribeRequest) aPMidasBaseRequest;
            if ("uin".equals(aPMidasBaseRequest.sessionId) || Scopes.OPEN_ID.equals(aPMidasBaseRequest.sessionId)) {
                map.put("c", "qqsubscribe");
            } else {
                map.put("c", "subscribe");
            }
            if (!TextUtils.isEmpty(aPMidasSubscribeRequest.productId)) {
                map.put("as", "1");
                map.put("productid", aPMidasSubscribeRequest.productId);
            }
            map.put("service", aPMidasSubscribeRequest.serviceCode);
            map.put("aid", aPMidasSubscribeRequest.remark);
            if (aPMidasSubscribeRequest.autoPay) {
                map.put("ap", "1");
            }
        } else if (aPMidasBaseRequest instanceof APMidasMonthRequest) {
            APMidasMonthRequest aPMidasMonthRequest = (APMidasMonthRequest) aPMidasBaseRequest;
            map.put("da", "1");
            map.put("c", aPMidasMonthRequest.serviceCode.toLowerCase());
            map.put("_newservice", "1");
            if (aPMidasMonthRequest.autoPay) {
                map.put("ap", "1");
            }
            if (!TextUtils.isEmpty(aPMidasBaseRequest.saveValue)) {
                map.put("as", "1");
            }
            map.put("aid", aPMidasMonthRequest.remark);
        }
        String str = APMidasPayAPI.env;
        if (APMidasPayAPI.ENV_DEV.equals(str)) {
            map.put("sandbox", "2");
        } else if ("test".equals(str)) {
            map.put("sandbox", "1");
        }
        return map2UrlParams(map);
    }

    private void initUI() {
        this.webPage.initUI(this);
        this.webPage.loadUrl(constructUrl());
    }

    private void initWebPage() {
        APPluginReportManager.getInstance().insertData(APPluginDataInterface.singleton().getLaunchInterface(), APPluginReportManager.MIDASPLUGIN_WEBPAGE_INIT, "", "");
        if (APX5.isX5Enabled(this)) {
            this.webPage = new APX5WebPage();
            APPluginReportManager.getInstance().insertData(APPluginDataInterface.singleton().getLaunchInterface(), APPluginReportManager.MIDASPLUGIN_WEBPAGE_X5, "", "");
        } else {
            this.webPage = new APSystemWebPage();
            APPluginReportManager.getInstance().insertData(APPluginDataInterface.singleton().getLaunchInterface(), APPluginReportManager.MIDASPLUGIN_WEBPAGE_SYSTEM, "", "");
        }
    }

    public static String map2UrlParams(HashMap<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                stringBuffer.append(entry.getKey());
                stringBuffer.append("=");
                stringBuffer.append(entry.getValue());
                stringBuffer.append("&");
            }
            if (!TextUtils.isEmpty(stringBuffer)) {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
        } catch (Exception unused) {
        }
        return stringBuffer.toString();
    }

    public static boolean startPureH5Pay(Context context, String str, String str2) {
        APLog.d(TAG, " Calling into startPureH5Pay caller = " + Thread.currentThread().getStackTrace()[3].toString());
        APPluginReportManager.getInstance().reportImmediatelyOneRecord(APMidasPluginInfo.LAUNCH_INTERFACE_LAUNCHPAY, APPluginReportManager.MIDASPLUGIN_LAUNCH_PURE_H5_ERROR_REASON, "scene=" + str2 + "&reason=" + str);
        if (context == null) {
            APLog.e(TAG, "Cannot start pure h5 pay with null context!");
            return false;
        }
        APMidasBaseRequest aPMidasBaseRequest = APMidasPayHelper.requestObject;
        if (aPMidasBaseRequest != null) {
            return startPureH5Pay(context, aPMidasBaseRequest);
        }
        APLog.e(TAG, "Cannot start pure h5 pay with null request object!");
        return false;
    }

    private void toPureH5Pay(APMidasBaseRequest aPMidasBaseRequest) {
        this.webPage.toPureH5Pay(this, aPMidasBaseRequest);
        String str = "https://pay.qq.com/h5/index.shtml?" + getPureH5PayURLParameters(aPMidasBaseRequest);
        APLog.d(TAG, "To pure h5 pay full url = " + str);
        this.webPage.loadUrl(str);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        try {
            if (a.f288014a == null) {
                a.f288014a = new Stack();
            }
            a.f288014a.push(this);
            initWebPage();
            Intent intent = getIntent();
            if (intent == null || !VALUE_PURE_H5.equals(intent.getStringExtra(KEY_TYPE))) {
                initUI();
            } else {
                toPureH5Pay((APMidasBaseRequest) intent.getSerializableExtra(KEY_REQUEST));
            }
        } catch (Exception e16) {
            String fullExceptionStacktrace = APPluginUtils.getFullExceptionStacktrace(e16);
            if (!TextUtils.isEmpty(fullExceptionStacktrace) && (fullExceptionStacktrace.contains("webview") || fullExceptionStacktrace.contains("Webview"))) {
                Toast.makeText(this, "\u7cfb\u7edf\u7ec4\u4ef6\u7f3a\u5931\uff0c\u8bf7\u9000\u51fa\u91cd\u8bd5", 0).show();
            }
            APPluginUtils.callbackInMidasPluginWithoutCaringAboutNewProcess(this, 100, "\u8fd4\u56de");
            finish();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            APLog.d(TAG, "onKey down = back!");
            APMidasResponse aPMidasResponse = new APMidasResponse();
            aPMidasResponse.resultCode = 100;
            aPMidasResponse.resultMsg = "\u8fd4\u56de";
            APMidasPayHelper.midasCallBack(aPMidasResponse);
            finish();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
    }

    private static boolean startPureH5Pay(Context context, APMidasBaseRequest aPMidasBaseRequest) {
        if (context == null) {
            APLog.e(TAG, "Cannot start pure h5 pay with null context!");
            return false;
        }
        Intent intent = new Intent();
        intent.setFlags(268435456);
        intent.setClass(context, APWebJSBridgeActivity.class);
        intent.putExtra(KEY_TYPE, VALUE_PURE_H5);
        intent.putExtra(KEY_REQUEST, aPMidasBaseRequest);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/midas/jsbridge/APWebJSBridgeActivity", "startPureH5Pay", "(Landroid/content/Context;Lcom/tencent/midas/api/request/APMidasBaseRequest;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/midas/jsbridge/APWebJSBridgeActivity", "startPureH5Pay", "(Landroid/content/Context;Lcom/tencent/midas/api/request/APMidasBaseRequest;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
