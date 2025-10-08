package com.tencent.mm.plugin.wallet_core.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class w0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBankCardTypeSelectUI f170724d;

    public w0(WalletBankCardTypeSelectUI walletBankCardTypeSelectUI) {
        this.f170724d = walletBankCardTypeSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletBankCardTypeSelectUI walletBankCardTypeSelectUI = this.f170724d;
        walletBankCardTypeSelectUI.hideVKB();
        walletBankCardTypeSelectUI.finish();
        return true;
    }
}
