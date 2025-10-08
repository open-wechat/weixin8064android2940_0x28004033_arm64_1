package com.tencent.mm.opensdk.diffdev.a;

import android.os.AsyncTask;
import android.util.Base64;
import com.tencent.mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.mm.opensdk.diffdev.OAuthListener;
import com.tencent.mm.opensdk.utils.Log;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class d extends AsyncTask<Void, Void, a> {

    /* renamed from: h */
    private static String f68154h = "https://open.weixin.qq.com/connect/sdk/qrconnect?appid=%s&noncestr=%s&timestamp=%s&scope=%s&signature=%s";
    private String appId;

    /* renamed from: i */
    private String f68155i;

    /* renamed from: j */
    private String f68156j;

    /* renamed from: k */
    private OAuthListener f68157k;

    /* renamed from: l */
    private f f68158l;
    private String scope;
    private String signature;

    public static class a {

        /* renamed from: m */
        public OAuthErrCode f68159m;

        /* renamed from: n */
        public String f68160n;

        /* renamed from: o */
        public String f68161o;

        /* renamed from: p */
        public String f68162p;

        /* renamed from: q */
        public int f68163q;

        /* renamed from: r */
        public String f68164r;

        /* renamed from: s */
        public byte[] f68165s;

        private a() {
        }

        public static a a(byte[] bArr) throws JSONException {
            OAuthErrCode oAuthErrCode;
            String str;
            a aVar = new a();
            if (bArr != null && bArr.length != 0) {
                try {
                } catch (Exception e16) {
                    str = String.format("parse fail, build String fail, ex = %s", e16.getMessage());
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr, ProtocolPackage.ServerEncoding));
                    int i16 = jSONObject.getInt("errcode");
                    if (i16 != 0) {
                        Log.e("MicroMsg.SDK.GetQRCodeResult", String.format("resp errcode = %d", Integer.valueOf(i16)));
                        aVar.f68159m = OAuthErrCode.WechatAuth_Err_NormalErr;
                        aVar.f68163q = i16;
                        aVar.f68164r = jSONObject.optString("errmsg");
                        return aVar;
                    }
                    String string = jSONObject.getJSONObject("qrcode").getString("qrcodebase64");
                    if (string != null && string.length() != 0) {
                        byte[] bArrDecode = Base64.decode(string, 0);
                        if (bArrDecode != null && bArrDecode.length != 0) {
                            aVar.f68159m = OAuthErrCode.WechatAuth_Err_OK;
                            aVar.f68165s = bArrDecode;
                            aVar.f68160n = jSONObject.getString("uuid");
                            String string2 = jSONObject.getString("appname");
                            aVar.f68161o = string2;
                            Log.d("MicroMsg.SDK.GetQRCodeResult", String.format("parse succ, save in memory, uuid = %s, appname = %s, imgBufLength = %d", aVar.f68160n, string2, Integer.valueOf(aVar.f68165s.length)));
                            return aVar;
                        }
                        Log.e("MicroMsg.SDK.GetQRCodeResult", "parse fail, qrcodeBuf is null");
                        aVar.f68159m = OAuthErrCode.WechatAuth_Err_JsonDecodeErr;
                        return aVar;
                    }
                    Log.e("MicroMsg.SDK.GetQRCodeResult", "parse fail, qrcodeBase64 is null");
                    aVar.f68159m = OAuthErrCode.WechatAuth_Err_JsonDecodeErr;
                    return aVar;
                } catch (Exception e17) {
                    str = String.format("parse json fail, ex = %s", e17.getMessage());
                    Log.e("MicroMsg.SDK.GetQRCodeResult", str);
                    oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
                    aVar.f68159m = oAuthErrCode;
                    return aVar;
                }
            }
            Log.e("MicroMsg.SDK.GetQRCodeResult", "parse fail, buf is null");
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_NetworkErr;
            aVar.f68159m = oAuthErrCode;
            return aVar;
        }
    }

    public d(String str, String str2, String str3, String str4, String str5, OAuthListener oAuthListener) {
        this.appId = str;
        this.scope = str2;
        this.f68155i = str3;
        this.f68156j = str4;
        this.signature = str5;
        this.f68157k = oAuthListener;
    }

    public final boolean a() {
        Log.i("MicroMsg.SDK.GetQRCodeTask", "cancelTask");
        f fVar = this.f68158l;
        return fVar == null ? cancel(true) : fVar.cancel(true);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ a doInBackground(Void[] voidArr) throws Throwable {
        Thread.currentThread().setName("OpenSdkGetQRCodeTask");
        Log.i("MicroMsg.SDK.GetQRCodeTask", "doInBackground");
        String str = String.format(f68154h, this.appId, this.f68155i, this.f68156j, this.scope, this.signature);
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrA = e.a(str);
        Log.d("MicroMsg.SDK.GetQRCodeTask", String.format("doInBackground, url = %s, time consumed = %d(ms)", str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return a.a(bArrA);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(a aVar) {
        a aVar2 = aVar;
        OAuthErrCode oAuthErrCode = aVar2.f68159m;
        if (oAuthErrCode != OAuthErrCode.WechatAuth_Err_OK) {
            Log.e("MicroMsg.SDK.GetQRCodeTask", String.format("onPostExecute, get qrcode fail, OAuthErrCode = %s", oAuthErrCode));
            this.f68157k.onAuthFinish(aVar2.f68159m, null);
            return;
        }
        Log.d("MicroMsg.SDK.GetQRCodeTask", "onPostExecute, get qrcode success imgBufSize = " + aVar2.f68165s.length);
        this.f68157k.onAuthGotQrcode(aVar2.f68162p, aVar2.f68165s);
        f fVar = new f(aVar2.f68160n, this.f68157k);
        this.f68158l = fVar;
        fVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }
}
