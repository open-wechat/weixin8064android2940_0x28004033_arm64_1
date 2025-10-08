package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeDetailUI f84526d;

    public h(AppBrandAuthorizeDetailUI appBrandAuthorizeDetailUI) {
        this.f84526d = appBrandAuthorizeDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int[] iArr = AppBrandAuthorizeDetailUI.f84063s;
        AppBrandAuthorizeDetailUI appBrandAuthorizeDetailUI = this.f84526d;
        appBrandAuthorizeDetailUI.N6();
        appBrandAuthorizeDetailUI.finish();
        return false;
    }
}
