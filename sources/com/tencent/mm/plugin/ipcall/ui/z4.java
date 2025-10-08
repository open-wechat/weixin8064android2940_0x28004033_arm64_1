package com.tencent.mm.plugin.ipcall.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class z4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallShareCouponUI f134620d;

    public z4(IPCallShareCouponUI iPCallShareCouponUI) {
        this.f134620d = iPCallShareCouponUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f134620d.finish();
        return true;
    }
}
