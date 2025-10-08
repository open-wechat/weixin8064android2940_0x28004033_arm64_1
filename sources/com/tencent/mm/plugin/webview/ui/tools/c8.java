package com.tencent.mm.plugin.webview.ui.tools;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class c8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f173993d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f173994e;

    /* renamed from: f */
    public final /* synthetic */ String f173995f;

    /* renamed from: g */
    public final /* synthetic */ boolean f173996g;

    public c8(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, String str, boolean z16) {
        this.f173993d = webViewUI;
        this.f173994e = mVar;
        this.f173995f = str;
        this.f173996g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f173993d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f173994e) == null) {
            return;
        }
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onWXDeviceBindStateChange fail, not ready", null);
            return;
        }
        boolean z16 = this.f173996g;
        Boolean boolValueOf = Boolean.valueOf(z16);
        String str = this.f173995f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onWXDeviceBindStateChange: device id = %s, isBound = %s", str, boolValueOf);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "parameter error!!!", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("deviceId", str);
        if (z16) {
            map.put("state", "bind");
        } else {
            map.put("state", "unbind");
        }
        com.tencent.mm.sdk.platformtools.x3.h(new gj4.s(mVar, gj4.x2.c("onWXDeviceBindStateChange", map, mVar.f247439q, mVar.f247440r)));
    }
}
