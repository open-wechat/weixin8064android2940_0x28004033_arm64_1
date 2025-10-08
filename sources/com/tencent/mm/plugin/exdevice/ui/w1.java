package com.tencent.mm.plugin.exdevice.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class w1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectedRouterActivateStateUI f94165d;

    public w1(ExdeviceConnectedRouterActivateStateUI exdeviceConnectedRouterActivateStateUI) {
        this.f94165d = exdeviceConnectedRouterActivateStateUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = ExdeviceConnectedRouterActivateStateUI.f93690q;
        this.f94165d.K6();
        return true;
    }
}
