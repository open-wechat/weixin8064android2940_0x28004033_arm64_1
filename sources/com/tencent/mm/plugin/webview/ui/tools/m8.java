package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class m8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f175637d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f175638e;

    public m8(n7 n7Var, WebViewUI webViewUI, Bundle bundle) {
        this.f175637d = webViewUI;
        this.f175638e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f175637d;
        if (webViewUI == null || webViewUI.isFinishing()) {
            return;
        }
        ((xb0.d4) ((yb0.k3) bv4.n0.c(yb0.k3.class))).getClass();
        com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a.b(this.f175638e);
    }
}
