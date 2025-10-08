package com.tencent.mm.plugin.webview.ui.tools;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class e8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f174057d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f174058e;

    /* renamed from: f */
    public final /* synthetic */ boolean f174059f;

    public e8(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, boolean z16) {
        this.f174057d = webViewUI;
        this.f174058e = mVar;
        this.f174059f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f174057d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f174058e) == null) {
            return;
        }
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onWXDeviceLanStateChange fail, not ready", null);
            return;
        }
        boolean z16 = this.f174059f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onWXDeviceLanStateChange: state = %s", Boolean.valueOf(z16));
        HashMap map = new HashMap();
        if (z16) {
            map.put("state", "on");
        } else {
            map.put("state", "off");
        }
        com.tencent.mm.sdk.platformtools.x3.h(new gj4.u(mVar, gj4.x2.c("onWXDeviceLanStateChange", map, mVar.f247439q, mVar.f247440r)));
    }
}
