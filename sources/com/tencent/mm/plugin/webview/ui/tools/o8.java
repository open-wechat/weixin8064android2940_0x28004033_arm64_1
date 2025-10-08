package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class o8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176570d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f176571e;

    public o8(n7 n7Var, WebViewUI webViewUI, Bundle bundle) {
        this.f176570d = webViewUI;
        this.f176571e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f176570d;
        if (webViewUI == null || webViewUI.isFinishing()) {
            return;
        }
        ((xb0.d4) ((yb0.k3) bv4.n0.c(yb0.k3.class))).getClass();
        com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a.c(1, this.f176571e);
    }
}
