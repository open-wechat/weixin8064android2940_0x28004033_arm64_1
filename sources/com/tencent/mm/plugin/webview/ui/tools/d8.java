package com.tencent.mm.plugin.webview.ui.tools;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class d8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f174037d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f174038e;

    /* renamed from: f */
    public final /* synthetic */ boolean f174039f;

    public d8(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, boolean z16) {
        this.f174037d = webViewUI;
        this.f174038e = mVar;
        this.f174039f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f174037d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f174038e) == null) {
            return;
        }
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onWXDeviceBTStateChange fail, not ready", null);
            return;
        }
        boolean z16 = this.f174039f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onWXDeviceBTStateChange: state = %s", Boolean.valueOf(z16));
        HashMap map = new HashMap();
        if (z16) {
            map.put("state", "on");
        } else {
            map.put("state", "off");
        }
        com.tencent.mm.sdk.platformtools.x3.h(new gj4.t(mVar, gj4.x2.c("onWXDeviceBluetoothStateChange", map, mVar.f247439q, mVar.f247440r)));
    }
}
