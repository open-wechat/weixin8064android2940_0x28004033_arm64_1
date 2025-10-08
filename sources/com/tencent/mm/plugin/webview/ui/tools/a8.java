package com.tencent.mm.plugin.webview.ui.tools;

import android.util.Base64;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f173864d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f173865e;

    /* renamed from: f */
    public final /* synthetic */ String f173866f;

    /* renamed from: g */
    public final /* synthetic */ byte[] f173867g;

    /* renamed from: h */
    public final /* synthetic */ boolean f173868h;

    /* renamed from: i */
    public final /* synthetic */ boolean f173869i;

    /* renamed from: m */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f173870m;

    public a8(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, String str, byte[] bArr, boolean z16, boolean z17, com.tencent.mm.plugin.webview.permission.v vVar) {
        this.f173864d = webViewUI;
        this.f173865e = mVar;
        this.f173866f = str;
        this.f173867g = bArr;
        this.f173868h = z16;
        this.f173869i = z17;
        this.f173870m = vVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        WebViewUI webViewUI = this.f173864d;
        if (webViewUI == null || webViewUI.isFinishing()) {
            return;
        }
        gj4.m mVar = this.f173865e;
        if (mVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewStubCallbackAIDLStub", "hakon can not call onScanWXDeviceResult, %s, %s", mVar, this.f173870m);
            return;
        }
        boolean z16 = this.f173869i;
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onScanWXDeviceResult fail, not ready", null);
            return;
        }
        Object[] objArr = new Object[3];
        boolean z17 = false;
        String str = this.f173866f;
        objArr[0] = str;
        boolean z18 = this.f173868h;
        objArr[1] = Boolean.valueOf(z18);
        byte[] bArr = this.f173867g;
        objArr[2] = Integer.valueOf(bArr == null ? 0 : bArr.length);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onScanWXDeviceResult: device id = %s, isCompleted = %s, %s", objArr);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "parameter error!!!", null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("deviceId", str);
            com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().getClass();
            if (bArr != null && bArr.length >= 9 && bArr[bArr.length - 7] == 1 && bArr[bArr.length - 8] == 1 && bArr[bArr.length - 9] == -2) {
                z17 = true;
            }
            if (z17 || (bArr != null && z16)) {
                jSONObject2.put("base64BroadcastData", Base64.encodeToString(bArr, 2));
            }
            jSONArray.put(jSONObject2);
            jSONObject.put("devices", jSONArray);
            if (z18) {
                jSONObject.put("isCompleted", "1");
            } else {
                jSONObject.put("isCompleted", "0");
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "Ex in onScanWXDeviceResult, %s", e16.getMessage());
        }
        String strD = gj4.x2.d("onScanWXDeviceResult", jSONObject, mVar.f247439q, mVar.f247440r);
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "hakon onScanWXDeviceResult, %s", strD);
            mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + strD + ")", null);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onScanWXDeviceResult, %s", e17.getMessage());
        }
        if (z16) {
            return;
        }
        com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().getClass();
    }
}
