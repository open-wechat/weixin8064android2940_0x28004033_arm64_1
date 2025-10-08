package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class fb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f174127d;

    public fb(WebViewUI webViewUI) {
        this.f174127d = webViewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WebViewUI webViewUI = this.f174127d;
        o55.r rVar = new o55.r(webViewUI.getContext(), menuItem.getActionView());
        rVar.F = true;
        rVar.f316732J = webViewUI.getString(R.string.k28);
        rVar.f316751y = new db(this);
        rVar.f316750x = new eb(this);
        rVar.m();
        return true;
    }
}
