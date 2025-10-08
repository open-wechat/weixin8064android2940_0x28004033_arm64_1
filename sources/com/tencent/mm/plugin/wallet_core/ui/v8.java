package com.tencent.mm.plugin.wallet_core.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class v8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSetPasswordUI f170659d;

    public v8(WalletSetPasswordUI walletSetPasswordUI) {
        this.f170659d = walletSetPasswordUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletSetPasswordUI walletSetPasswordUI = this.f170659d;
        if (!walletSetPasswordUI.needConfirmFinish()) {
            walletSetPasswordUI.finish();
            return false;
        }
        walletSetPasswordUI.hideVKB();
        walletSetPasswordUI.showDialog(1000);
        return false;
    }
}
