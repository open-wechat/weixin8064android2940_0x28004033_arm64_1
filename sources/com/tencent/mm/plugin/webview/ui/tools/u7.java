package com.tencent.mm.plugin.webview.ui.tools;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class u7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176745d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176746e;

    /* renamed from: f */
    public final /* synthetic */ int f176747f;

    public u7(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, int i16) {
        this.f176745d = webViewUI;
        this.f176746e = mVar;
        this.f176747f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f176745d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f176746e) == null) {
            return;
        }
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onNfcTouch fail, not ready", null);
            return;
        }
        int i16 = this.f176747f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onNfcTouch errCode=%d", Integer.valueOf(i16));
        HashMap map = new HashMap();
        map.put("errCode", Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.x3.h(new gj4.k0(mVar, gj4.x2.c("onNfcTouch", map, mVar.f247439q, mVar.f247440r)));
    }
}
