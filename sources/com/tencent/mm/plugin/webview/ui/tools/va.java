package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class va implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f176782d;

    public va(WebViewUI webViewUI) {
        this.f176782d = webViewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WebViewUI webViewUI = this.f176782d;
        if (webViewUI.getIntent().getBooleanExtra("hide_close_btn", false)) {
            return true;
        }
        webViewUI.hideVKB();
        webViewUI.h8();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "on back btn press", null);
        return true;
    }
}
