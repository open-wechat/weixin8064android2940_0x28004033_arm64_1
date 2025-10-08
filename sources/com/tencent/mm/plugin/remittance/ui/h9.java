package com.tencent.mm.plugin.remittance.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class h9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletMerchantPayUI f148437d;

    public h9(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148437d = walletMerchantPayUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "click back btn", null);
        WalletMerchantPayUI walletMerchantPayUI = this.f148437d;
        walletMerchantPayUI.Q6(walletMerchantPayUI.f148300x, 1);
        walletMerchantPayUI.finish();
        return false;
    }
}
