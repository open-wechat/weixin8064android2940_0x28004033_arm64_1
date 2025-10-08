package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletChangeLoanRepayBankcardUI f168770d;

    public m(WalletChangeLoanRepayBankcardUI walletChangeLoanRepayBankcardUI) {
        this.f168770d = walletChangeLoanRepayBankcardUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f168770d.setResult(-1, null);
        return true;
    }
}
