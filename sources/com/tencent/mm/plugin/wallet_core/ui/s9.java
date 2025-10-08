package com.tencent.mm.plugin.wallet_core.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class s9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletVerifyCodeUI f170585d;

    public s9(WalletVerifyCodeUI walletVerifyCodeUI) {
        this.f170585d = walletVerifyCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletVerifyCodeUI walletVerifyCodeUI = this.f170585d;
        walletVerifyCodeUI.hideVKB();
        if (walletVerifyCodeUI.needConfirmFinish()) {
            walletVerifyCodeUI.showDialog(1000);
            return false;
        }
        walletVerifyCodeUI.finish();
        return false;
    }
}
