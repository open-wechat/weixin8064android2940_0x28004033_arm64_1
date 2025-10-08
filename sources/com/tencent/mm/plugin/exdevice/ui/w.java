package com.tencent.mm.plugin.exdevice.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class w implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceBindDeviceGuideUI f94163d;

    public w(ExdeviceBindDeviceGuideUI exdeviceBindDeviceGuideUI) {
        this.f94163d = exdeviceBindDeviceGuideUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f94163d.finish();
        return true;
    }
}
