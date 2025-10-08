package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class hb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f174765d;

    public hb(WebViewUI webViewUI) {
        this.f174765d = webViewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WebViewUI webViewUI = this.f174765d;
        if (webViewUI.f173794t1.f(webViewUI.l7())) {
            com.tencent.mm.plugin.webview.model.s5.a(webViewUI.t7(), 6);
        } else {
            com.tencent.mm.plugin.webview.model.s5.a(webViewUI.t7(), 5);
        }
        webViewUI.J8();
        webViewUI.f173798u2.c();
        com.tencent.mm.plugin.webview.core.c3 c3Var = webViewUI.C1;
        if (c3Var != null) {
            c3Var.P0(2);
        }
        a6 a6Var = webViewUI.f173764h2;
        if (a6Var == null) {
            return true;
        }
        a6Var.Y(49, 0, 0, com.tencent.mm.plugin.webview.model.n5.CLICK);
        return true;
    }
}
