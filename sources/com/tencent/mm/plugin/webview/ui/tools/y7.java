package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class y7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f177485d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f177486e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f177487f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f177488g;

    public y7(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, Bundle bundle) {
        this.f177485d = webViewUI;
        this.f177486e = mVar;
        this.f177487f = vVar;
        this.f177488g = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        com.tencent.mm.plugin.webview.permission.v vVar;
        WebViewUI webViewUI = this.f177485d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f177486e) == null || (vVar = this.f177487f) == null || !vVar.c().f(42)) {
            return;
        }
        mVar.B(this.f177488g, "download_succ");
    }
}
