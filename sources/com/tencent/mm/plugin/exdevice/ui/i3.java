package com.tencent.mm.plugin.exdevice.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class i3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceManageDeviceUI f93957d;

    public i3(ExdeviceManageDeviceUI exdeviceManageDeviceUI) {
        this.f93957d = exdeviceManageDeviceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f93957d.finish();
        return true;
    }
}
