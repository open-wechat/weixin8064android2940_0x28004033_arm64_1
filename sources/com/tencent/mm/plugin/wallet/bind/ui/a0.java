package com.tencent.mm.plugin.wallet.bind.ui;

/* loaded from: classes10.dex */
public class a0 implements hf4.i {

    /* renamed from: a */
    public final /* synthetic */ WalletBindUI f168588a;

    public a0(WalletBindUI walletBindUI) {
        this.f168588a = walletBindUI;
    }

    @Override // hf4.i
    public void run(int i16) {
        WalletBindUI walletBindUI = this.f168588a;
        if (i16 == -1) {
            walletBindUI.setResult(-1);
            int i17 = WalletBindUI.f168554u;
            walletBindUI.P6(-1);
        } else {
            walletBindUI.setResult(0);
            int i18 = WalletBindUI.f168554u;
            walletBindUI.P6(0);
        }
    }
}
