package com.tencent.mm.plugin.wallet_core.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class e7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPwdConfirmUI f170222d;

    public e7(WalletPwdConfirmUI walletPwdConfirmUI) {
        this.f170222d = walletPwdConfirmUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletPwdConfirmUI walletPwdConfirmUI = this.f170222d;
        if (!walletPwdConfirmUI.needConfirmFinish()) {
            walletPwdConfirmUI.finish();
            return false;
        }
        walletPwdConfirmUI.hideVKB();
        walletPwdConfirmUI.showDialog(1000);
        return false;
    }
}
