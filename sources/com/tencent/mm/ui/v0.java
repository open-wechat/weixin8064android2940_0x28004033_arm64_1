package com.tencent.mm.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class v0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandNotifySettingsUI f197717d;

    public v0(AppBrandNotifySettingsUI appBrandNotifySettingsUI) {
        this.f197717d = appBrandNotifySettingsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f197717d.finish();
        return false;
    }
}
