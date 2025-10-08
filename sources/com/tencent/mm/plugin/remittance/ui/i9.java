package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class i9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletMerchantPayUI f148450d;

    public i9(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148450d = walletMerchantPayUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletMerchantPayUI walletMerchantPayUI = this.f148450d;
        if (walletMerchantPayUI.W == 2 && walletMerchantPayUI.isHandleAutoShowNormalStWcKb() && !walletMerchantPayUI.f148295s) {
            walletMerchantPayUI.showNormalStWcKb();
        }
    }
}
