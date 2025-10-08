package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;

/* loaded from: classes8.dex */
public class f5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherUI f84473d;

    public f5(AppBrandLauncherUI appBrandLauncherUI) {
        this.f84473d = appBrandLauncherUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f84473d.finish();
        return true;
    }
}
