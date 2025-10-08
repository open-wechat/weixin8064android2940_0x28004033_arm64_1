package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class ub implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandVoIPDeviceListAuthorizeUI f85025d;

    public ub(AppBrandVoIPDeviceListAuthorizeUI appBrandVoIPDeviceListAuthorizeUI) {
        this.f85025d = appBrandVoIPDeviceListAuthorizeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f85025d.finish();
        return false;
    }
}
