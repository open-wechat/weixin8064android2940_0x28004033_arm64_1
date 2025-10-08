package com.tencent.mm.plugin.remittance.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class k1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148463d;

    public k1(RemittanceBaseUI remittanceBaseUI) {
        this.f148463d = remittanceBaseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        RemittanceBaseUI remittanceBaseUI = this.f148463d;
        com.tencent.mm.wallet_core.ui.r1.Y(remittanceBaseUI.getContext(), remittanceBaseUI.T, false);
        return false;
    }
}
