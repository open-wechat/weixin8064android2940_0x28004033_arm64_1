package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class z5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandOpenWeRunSettingUI f85136d;

    public z5(AppBrandOpenWeRunSettingUI appBrandOpenWeRunSettingUI) {
        this.f85136d = appBrandOpenWeRunSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f85136d.finish();
        return true;
    }
}
