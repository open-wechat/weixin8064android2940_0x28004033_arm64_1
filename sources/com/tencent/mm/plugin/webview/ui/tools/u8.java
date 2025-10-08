package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class u8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176748d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176749e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f176750f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f176751g;

    public u8(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, Bundle bundle) {
        this.f176748d = webViewUI;
        this.f176749e = mVar;
        this.f176750f = vVar;
        this.f176751g = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        com.tencent.mm.plugin.webview.permission.v vVar;
        WebViewUI webViewUI = this.f176748d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f176749e) == null || (vVar = this.f176750f) == null || !vVar.c().f(42)) {
            return;
        }
        mVar.B(this.f176751g, "download_removed");
    }
}
