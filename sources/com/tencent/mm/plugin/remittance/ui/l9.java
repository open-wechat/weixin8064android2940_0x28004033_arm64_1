package com.tencent.mm.plugin.remittance.ui;

import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public class l9 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a */
    public final /* synthetic */ WalletMerchantPayUI f148506a;

    public l9(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148506a = walletMerchantPayUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public void onVisibleStateChange(boolean z16) {
        int i16 = WalletMerchantPayUI.Y;
        WalletMerchantPayUI walletMerchantPayUI = this.f148506a;
        walletMerchantPayUI.getClass();
        if (z16) {
            return;
        }
        walletMerchantPayUI.f148297u.scrollTo(0, 0);
        WalletFormView walletFormView = walletMerchantPayUI.f148288i;
        if (walletFormView == null || walletFormView.getVisibility() != 0) {
            return;
        }
        walletMerchantPayUI.f148288i.setFocusable(false);
    }
}
