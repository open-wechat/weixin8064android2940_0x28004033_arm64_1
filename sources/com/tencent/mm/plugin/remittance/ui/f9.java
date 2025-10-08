package com.tencent.mm.plugin.remittance.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class f9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletMerchantPayUI f148415d;

    public f9(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148415d = walletMerchantPayUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "click back btn", null);
        int i16 = WalletMerchantPayUI.Y;
        WalletMerchantPayUI walletMerchantPayUI = this.f148415d;
        if (walletMerchantPayUI.needConfirmFinish()) {
            walletMerchantPayUI.hideVKB();
            walletMerchantPayUI.showDialog(1000);
        } else {
            walletMerchantPayUI.Q6(walletMerchantPayUI.f148300x, 1);
            walletMerchantPayUI.finish();
        }
        return true;
    }
}
