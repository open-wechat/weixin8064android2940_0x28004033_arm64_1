package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBalancePrivacyUI f168968d;

    public d(WalletBalancePrivacyUI walletBalancePrivacyUI) {
        this.f168968d = walletBalancePrivacyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f168968d.finish();
        return true;
    }
}
