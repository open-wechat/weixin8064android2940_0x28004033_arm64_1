package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class x8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f148710d;

    /* renamed from: e */
    public final /* synthetic */ WalletMerchantPayUI f148711e;

    public x8(WalletMerchantPayUI walletMerchantPayUI, boolean z16) {
        this.f148711e = walletMerchantPayUI;
        this.f148710d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f148710d) {
            WalletMerchantPayUI walletMerchantPayUI = this.f148711e;
            walletMerchantPayUI.f148288i.setHint("");
            walletMerchantPayUI.f148288i.getContentEt().requestFocus();
        }
    }
}
