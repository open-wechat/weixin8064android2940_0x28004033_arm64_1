package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class m9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletMerchantPayUI f148520d;

    public m9(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148520d = walletMerchantPayUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletMerchantPayUI walletMerchantPayUI = this.f148520d;
        walletMerchantPayUI.N = walletMerchantPayUI.L.getWidth();
        walletMerchantPayUI.f148283J.setVisibility(8);
        int i16 = walletMerchantPayUI.N;
    }
}
