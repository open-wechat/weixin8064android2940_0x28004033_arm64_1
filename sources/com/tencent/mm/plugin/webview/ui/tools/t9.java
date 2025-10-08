package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class t9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176724d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176725e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f176726f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f176727g;

    public t9(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, Bundle bundle) {
        this.f176724d = webViewUI;
        this.f176725e = mVar;
        this.f176726f = vVar;
        this.f176727g = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        com.tencent.mm.plugin.webview.permission.v vVar;
        WebViewUI webViewUI = this.f176724d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f176725e) == null || (vVar = this.f176726f) == null || !vVar.c().f(42)) {
            return;
        }
        mVar.B(this.f176727g, "download_start");
    }
}
