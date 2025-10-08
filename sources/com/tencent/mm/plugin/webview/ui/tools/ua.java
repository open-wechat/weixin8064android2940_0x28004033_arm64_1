package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;

/* loaded from: classes6.dex */
public class ua implements com.tencent.xweb.g1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f176759a;

    public ua(WebViewUI webViewUI) {
        this.f176759a = webViewUI;
    }

    @Override // com.tencent.xweb.g1
    public void d(int i16, int i17, int i18, int i19, View view) {
        y45.e2 e2Var = this.f176759a.f173765h3;
        if (e2Var != null) {
            e2Var.d(i16, i17, i18, i19, view);
        }
    }

    @Override // com.tencent.xweb.g1
    public void e(int i16, int i17, boolean z16, boolean z17, View view) {
        y45.e2 e2Var = this.f176759a.f173765h3;
        if (e2Var != null) {
            e2Var.e(i16, i17, z16, z17, view);
        }
    }

    @Override // com.tencent.xweb.g1
    public boolean f(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16, View view) {
        WebViewUI webViewUI = this.f176759a;
        if (webViewUI.f173760g == null) {
            return false;
        }
        y45.e2 e2Var = webViewUI.f173765h3;
        if (e2Var == null) {
            return true;
        }
        e2Var.m(i16, i17, i18, i19, i26, i27, i28, i29, z16);
        return true;
    }

    @Override // com.tencent.xweb.g1
    public void g(int i16) {
    }
}
