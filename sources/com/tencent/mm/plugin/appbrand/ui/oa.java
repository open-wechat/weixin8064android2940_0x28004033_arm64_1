package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;

/* loaded from: classes8.dex */
public final class oa implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandUserInfoAuthorizeUI f84674d;

    public oa(AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI) {
        this.f84674d = appBrandUserInfoAuthorizeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f84674d.finish();
        return false;
    }
}
