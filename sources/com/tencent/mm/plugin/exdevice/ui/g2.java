package com.tencent.mm.plugin.exdevice.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class g2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceDeviceProfileUI f93917d;

    public g2(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI) {
        this.f93917d = exdeviceDeviceProfileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f93917d.finish();
        return false;
    }
}
