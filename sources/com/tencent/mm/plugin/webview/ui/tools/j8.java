package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class j8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f174816d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f174817e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f174818f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f174819g;

    public j8(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, Bundle bundle) {
        this.f174816d = webViewUI;
        this.f174817e = mVar;
        this.f174818f = vVar;
        this.f174819g = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        com.tencent.mm.plugin.webview.permission.v vVar;
        WebViewUI webViewUI = this.f174816d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f174817e) == null || (vVar = this.f174818f) == null || !vVar.c().f(42)) {
            return;
        }
        mVar.B(this.f174819g, "download_fail");
    }
}
