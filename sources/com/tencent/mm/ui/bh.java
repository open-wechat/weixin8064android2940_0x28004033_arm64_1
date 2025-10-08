package com.tencent.mm.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class bh implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServiceNotifySettingsUI f186293d;

    public bh(ServiceNotifySettingsUI serviceNotifySettingsUI) {
        this.f186293d = serviceNotifySettingsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f186293d.finish();
        return false;
    }
}
