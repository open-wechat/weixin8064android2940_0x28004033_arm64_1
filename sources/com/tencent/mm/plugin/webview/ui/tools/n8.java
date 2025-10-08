package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class n8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f175810d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f175811e;

    public n8(n7 n7Var, WebViewUI webViewUI, Bundle bundle) {
        this.f175810d = webViewUI;
        this.f175811e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f175810d;
        if (webViewUI == null || webViewUI.isFinishing()) {
            return;
        }
        ((xb0.d4) ((yb0.k3) bv4.n0.c(yb0.k3.class))).getClass();
        com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a.c(2, this.f175811e);
    }
}
