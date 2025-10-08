package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class q9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176631d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176632e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f176633f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f176634g;

    public q9(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, Bundle bundle) {
        this.f176631d = webViewUI;
        this.f176632e = mVar;
        this.f176633f = vVar;
        this.f176634g = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        com.tencent.mm.plugin.webview.permission.v vVar;
        WebViewUI webViewUI = this.f176631d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f176632e) == null || (vVar = this.f176633f) == null || !vVar.c().f(42)) {
            return;
        }
        mVar.B(this.f176634g, "download_resumed");
    }
}
