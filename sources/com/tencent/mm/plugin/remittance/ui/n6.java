package com.tencent.mm.plugin.remittance.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class n6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceF2fLargeMoneyUI f148532d;

    public n6(RemittanceF2fLargeMoneyUI remittanceF2fLargeMoneyUI) {
        this.f148532d = remittanceF2fLargeMoneyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f148532d.finish();
        return true;
    }
}
