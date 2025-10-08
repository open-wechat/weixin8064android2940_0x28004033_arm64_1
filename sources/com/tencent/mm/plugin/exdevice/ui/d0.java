package com.tencent.mm.plugin.exdevice.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class d0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceBindDeviceUI f93877d;

    public d0(ExdeviceBindDeviceUI exdeviceBindDeviceUI) {
        this.f93877d = exdeviceBindDeviceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f93877d.finish();
        return true;
    }
}
