package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;

/* loaded from: classes8.dex */
public class x5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandNearbyEmptyUI f85103d;

    public x5(AppBrandNearbyEmptyUI appBrandNearbyEmptyUI) {
        this.f85103d = appBrandNearbyEmptyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f85103d.onBackPressed();
        return true;
    }
}
