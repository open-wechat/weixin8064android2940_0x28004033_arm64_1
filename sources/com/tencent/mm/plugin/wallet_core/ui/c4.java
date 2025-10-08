package com.tencent.mm.plugin.wallet_core.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class c4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletConfirmCardIDUI f170140d;

    public c4(WalletConfirmCardIDUI walletConfirmCardIDUI) {
        this.f170140d = walletConfirmCardIDUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletConfirmCardIDUI walletConfirmCardIDUI = this.f170140d;
        if (!walletConfirmCardIDUI.needConfirmFinish()) {
            walletConfirmCardIDUI.finish();
            return false;
        }
        walletConfirmCardIDUI.hideVKB();
        walletConfirmCardIDUI.showDialog(1000);
        return false;
    }
}
