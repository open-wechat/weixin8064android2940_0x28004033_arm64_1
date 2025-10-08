package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class e9 implements g7 {

    /* renamed from: a */
    public final /* synthetic */ WalletMerchantPayUI f148387a;

    public e9(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148387a = walletMerchantPayUI;
    }

    @Override // com.tencent.mm.plugin.remittance.ui.g7
    public void onResult(boolean z16, String str, String str2) {
        WalletMerchantPayUI walletMerchantPayUI = this.f148387a;
        if (!z16) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                walletMerchantPayUI.f148302z = "";
            } else {
                walletMerchantPayUI.f148302z = str;
            }
            int i16 = WalletMerchantPayUI.Y;
            walletMerchantPayUI.T6();
        }
        walletMerchantPayUI.f148288i.p();
        walletMerchantPayUI.showNormalStWcKb();
    }
}
