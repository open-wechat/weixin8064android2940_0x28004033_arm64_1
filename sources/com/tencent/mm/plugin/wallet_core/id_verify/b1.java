package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class b1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletRealNameVerifyUI f169321d;

    public b1(WalletRealNameVerifyUI walletRealNameVerifyUI) {
        this.f169321d = walletRealNameVerifyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletRealNameVerifyUI walletRealNameVerifyUI = this.f169321d;
        a aVar = (a) walletRealNameVerifyUI.getProcess();
        if (aVar != null) {
            aVar.c(walletRealNameVerifyUI, 0);
        }
        walletRealNameVerifyUI.finish();
        return true;
    }
}
