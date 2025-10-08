package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes6.dex */
public class x0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBankCardTypeSelectUI f170751d;

    public x0(WalletBankCardTypeSelectUI walletBankCardTypeSelectUI) {
        this.f170751d = walletBankCardTypeSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        WalletBankCardTypeSelectUI walletBankCardTypeSelectUI = this.f170751d;
        intent.putExtra("bank_card_acc_name", walletBankCardTypeSelectUI.f169824f);
        com.tencent.mm.sdk.platformtools.m2.j("WalletBankCardTypeSelectUI", "item bank: %s", walletBankCardTypeSelectUI.f169824f);
        walletBankCardTypeSelectUI.setResult(-1, intent);
        walletBankCardTypeSelectUI.finish();
        return true;
    }
}
