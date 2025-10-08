package com.tencent.mm.plugin.recharge.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class x0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f146034d;

    public x0(RechargeUI rechargeUI) {
        this.f146034d = rechargeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        RechargeUI rechargeUI = this.f146034d;
        rechargeUI.hideVKB();
        rechargeUI.finish();
        return true;
    }
}
