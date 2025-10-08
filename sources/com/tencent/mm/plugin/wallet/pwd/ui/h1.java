package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class h1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLuckyMoneyRefundWayUI f168992d;

    public h1(WalletLuckyMoneyRefundWayUI walletLuckyMoneyRefundWayUI) {
        this.f168992d = walletLuckyMoneyRefundWayUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f168992d.finish();
        return false;
    }
}
