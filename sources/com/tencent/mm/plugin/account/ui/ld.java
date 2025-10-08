package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class ld implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RegAffiliateAccountUI f69682d;

    public ld(RegAffiliateAccountUI regAffiliateAccountUI) {
        this.f69682d = regAffiliateAccountUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f69682d.onBackPressed();
        return true;
    }
}
