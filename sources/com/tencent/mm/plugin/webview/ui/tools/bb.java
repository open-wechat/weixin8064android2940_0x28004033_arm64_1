package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class bb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f173939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f173940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f173941f;

    public bb(WebViewUI webViewUI, boolean z16, String str) {
        this.f173941f = webViewUI;
        this.f173939d = z16;
        this.f173940e = str;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean z16 = this.f173939d;
        WebViewUI webViewUI = this.f173941f;
        if (z16) {
            webViewUI.H8(this.f173940e);
            return true;
        }
        webViewUI.J8();
        com.tencent.mm.plugin.webview.core.c3 c3Var = webViewUI.C1;
        if (c3Var == null) {
            return true;
        }
        c3Var.P0(2);
        return true;
    }
}
