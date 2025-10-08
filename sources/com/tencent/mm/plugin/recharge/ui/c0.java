package com.tencent.mm.plugin.recharge.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class c0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PhoneRechargeUI f145929d;

    public c0(PhoneRechargeUI phoneRechargeUI) {
        this.f145929d = phoneRechargeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        PhoneRechargeUI phoneRechargeUI = this.f145929d;
        phoneRechargeUI.hideVKB();
        phoneRechargeUI.finish();
        return true;
    }
}
