package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class p8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176587d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f176588e;

    public p8(n7 n7Var, WebViewUI webViewUI, Bundle bundle) {
        this.f176587d = webViewUI;
        this.f176588e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f176587d;
        if (webViewUI == null || webViewUI.isFinishing()) {
            return;
        }
        Bundle bundle = this.f176588e;
        int i16 = bundle != null ? bundle.getInt("key_image_pos", -1) : -1;
        int i17 = bundle != null ? bundle.getInt("key_webview_id", -1) : -1;
        ((xb0.d4) ((yb0.k3) bv4.n0.c(yb0.k3.class))).getClass();
        hk4.a.f262448a.a(i17, i16);
    }
}
