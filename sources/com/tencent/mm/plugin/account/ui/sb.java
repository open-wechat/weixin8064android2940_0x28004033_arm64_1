package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class sb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileLoginOrForceReg f69818d;

    public sb(MobileLoginOrForceReg mobileLoginOrForceReg) {
        this.f69818d = mobileLoginOrForceReg;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = MobileLoginOrForceReg.P;
        this.f69818d.N6();
        ql3.f.INSTANCE.idkeyStat(2096L, 4L, 1L, false);
        return false;
    }
}
