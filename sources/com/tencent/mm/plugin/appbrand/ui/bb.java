package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;

/* loaded from: classes8.dex */
public final class bb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandUserProfileAuthorizeUI f84382d;

    public bb(AppBrandUserProfileAuthorizeUI appBrandUserProfileAuthorizeUI) {
        this.f84382d = appBrandUserProfileAuthorizeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f84382d.finish();
        return false;
    }
}
