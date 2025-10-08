package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class f9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f174122d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f174123e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f174124f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f174125g;

    public f9(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, Bundle bundle) {
        this.f174122d = webViewUI;
        this.f174123e = mVar;
        this.f174124f = vVar;
        this.f174125g = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        com.tencent.mm.plugin.webview.permission.v vVar;
        WebViewUI webViewUI = this.f174122d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f174123e) == null || (vVar = this.f174124f) == null || !vVar.c().f(42)) {
            return;
        }
        mVar.B(this.f174125g, "download_pause");
    }
}
