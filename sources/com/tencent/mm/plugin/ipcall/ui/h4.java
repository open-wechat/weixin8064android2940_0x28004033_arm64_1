package com.tencent.mm.plugin.ipcall.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class h4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallShareCouponCardUI f134377d;

    public h4(IPCallShareCouponCardUI iPCallShareCouponCardUI) {
        this.f134377d = iPCallShareCouponCardUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f134377d.finish();
        return true;
    }
}
