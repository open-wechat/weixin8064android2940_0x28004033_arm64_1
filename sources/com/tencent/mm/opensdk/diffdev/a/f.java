package com.tencent.mm.opensdk.diffdev.a;

import android.os.AsyncTask;
import com.tencent.mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.mm.opensdk.diffdev.OAuthListener;
import com.tencent.mm.opensdk.utils.Log;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
final class f extends AsyncTask<Void, Void, a> {

    /* renamed from: k, reason: collision with root package name */
    private OAuthListener f68166k;

    /* renamed from: n, reason: collision with root package name */
    private String f68167n;

    /* renamed from: t, reason: collision with root package name */
    private int f68168t;
    private String url;

    public static class a {

        /* renamed from: m, reason: collision with root package name */
        public OAuthErrCode f68169m;

        /* renamed from: u, reason: collision with root package name */
        public String f68170u;

        /* renamed from: v, reason: collision with root package name */
        public int f68171v;

        public static a b(byte[] bArr) throws JSONException {
            OAuthErrCode oAuthErrCode;
            String str;
            OAuthErrCode oAuthErrCode2;
            a aVar = new a();
            Log.d("MicroMsg.SDK.NoopingResult", "star parse NoopingResult");
            if (bArr != null && bArr.length != 0) {
                try {
                } catch (Exception e16) {
                    str = String.format("parse fail, build String fail, ex = %s", e16.getMessage());
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr, ProtocolPackage.ServerEncoding));
                    int i16 = jSONObject.getInt("wx_errcode");
                    aVar.f68171v = i16;
                    Log.d("MicroMsg.SDK.NoopingResult", String.format("nooping uuidStatusCode = %d", Integer.valueOf(i16)));
                    int i17 = aVar.f68171v;
                    if (i17 == 408) {
                        oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_OK;
                    } else if (i17 != 500) {
                        switch (i17) {
                            case 402:
                                oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_Timeout;
                                break;
                            case 403:
                                oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_Cancel;
                                break;
                            case 404:
                                oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_OK;
                                break;
                            case 405:
                                aVar.f68169m = OAuthErrCode.WechatAuth_Err_OK;
                                aVar.f68170u = jSONObject.getString("wx_code");
                                return aVar;
                            default:
                                oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_NormalErr;
                                break;
                        }
                    } else {
                        oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_NormalErr;
                    }
                    aVar.f68169m = oAuthErrCode2;
                    return aVar;
                } catch (Exception e17) {
                    str = String.format("parse json fail, ex = %s", e17.getMessage());
                    Log.e("MicroMsg.SDK.NoopingResult", str);
                    oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
                    aVar.f68169m = oAuthErrCode;
                    return aVar;
                }
            }
            Log.e("MicroMsg.SDK.NoopingResult", "parse fail, buf is null");
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_NetworkErr;
            aVar.f68169m = oAuthErrCode;
            return aVar;
        }
    }

    public f(String str, OAuthListener oAuthListener) {
        this.f68167n = str;
        this.f68166k = oAuthListener;
        this.url = String.format("https://long.open.weixin.qq.com/connect/l/qrconnect?f=json&uuid=%s", str);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ a doInBackground(Void[] voidArr) throws Throwable {
        a aVar;
        OAuthErrCode oAuthErrCode;
        String str;
        Thread.currentThread().setName("OpenSdkNoopingTask");
        String str2 = this.f68167n;
        if (str2 == null || str2.length() == 0) {
            Log.e("MicroMsg.SDK.NoopingTask", "run fail, uuid is null");
            aVar = new a();
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
        } else {
            Log.i("MicroMsg.SDK.NoopingTask", "doInBackground start " + isCancelled());
            while (!isCancelled()) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.url);
                if (this.f68168t == 0) {
                    str = "";
                } else {
                    str = "&last=" + this.f68168t;
                }
                sb6.append(str);
                String string = sb6.toString();
                long jCurrentTimeMillis = System.currentTimeMillis();
                byte[] bArrA = e.a(string);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                a aVarB = a.b(bArrA);
                Log.d("MicroMsg.SDK.NoopingTask", String.format("nooping, url = %s, errCode = %s, uuidStatusCode = %d, time consumed = %d(ms)", string, aVarB.f68169m.toString(), Integer.valueOf(aVarB.f68171v), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis)));
                OAuthErrCode oAuthErrCode2 = aVarB.f68169m;
                if (oAuthErrCode2 != OAuthErrCode.WechatAuth_Err_OK) {
                    Log.e("MicroMsg.SDK.NoopingTask", String.format("nooping fail, errCode = %s, uuidStatusCode = %d", oAuthErrCode2.toString(), Integer.valueOf(aVarB.f68171v)));
                    return aVarB;
                }
                int i16 = aVarB.f68171v;
                this.f68168t = i16;
                if (i16 == g.UUID_SCANED.getCode()) {
                    this.f68166k.onQrcodeScanned();
                } else if (aVarB.f68171v != g.UUID_KEEP_CONNECT.getCode() && aVarB.f68171v == g.UUID_CONFIRM.getCode()) {
                    String str3 = aVarB.f68170u;
                    if (str3 == null || str3.length() == 0) {
                        Log.e("MicroMsg.SDK.NoopingTask", "nooping fail, confirm with an empty code!!!");
                        aVarB.f68169m = OAuthErrCode.WechatAuth_Err_NormalErr;
                    }
                    return aVarB;
                }
            }
            Log.i("MicroMsg.SDK.NoopingTask", "IDiffDevOAuth.stopAuth / detach invoked");
            aVar = new a();
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_Auth_Stopped;
        }
        aVar.f68169m = oAuthErrCode;
        return aVar;
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(a aVar) {
        a aVar2 = aVar;
        this.f68166k.onAuthFinish(aVar2.f68169m, aVar2.f68170u);
    }
}
