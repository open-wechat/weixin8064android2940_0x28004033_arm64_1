package com.tencent.mm.plugin.wallet_core.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class u8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletSelectProfessionUI f170623d;

    public u8(WalletSelectProfessionUI walletSelectProfessionUI) {
        this.f170623d = walletSelectProfessionUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletSelectProfessionUI walletSelectProfessionUI = this.f170623d;
        walletSelectProfessionUI.setResult(0);
        walletSelectProfessionUI.finish();
        return true;
    }
}
