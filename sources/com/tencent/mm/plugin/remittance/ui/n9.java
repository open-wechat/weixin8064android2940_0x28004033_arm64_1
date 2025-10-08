package com.tencent.mm.plugin.remittance.ui;

import android.widget.RelativeLayout;

/* loaded from: classes10.dex */
public class n9 implements z95.k0 {

    /* renamed from: a */
    public final /* synthetic */ WalletMerchantPayUI f148539a;

    public n9(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148539a = walletMerchantPayUI;
    }

    @Override // z95.k0
    public void a(CharSequence charSequence) {
        WalletMerchantPayUI walletMerchantPayUI = this.f148539a;
        int i16 = walletMerchantPayUI.A;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "mAmountRemindBit == 0", null);
            walletMerchantPayUI.f148283J.setVisibility(8);
            return;
        }
        long jLongValue = new Double(com.tencent.mm.sdk.platformtools.x8.F(charSequence.toString(), 0.0d)).longValue();
        int i17 = 0;
        int i18 = 0;
        while (jLongValue != 0) {
            int i19 = (int) (jLongValue % 10);
            jLongValue /= 10;
            i17++;
            i18 = i19;
        }
        if (i17 < walletMerchantPayUI.A) {
            walletMerchantPayUI.f148283J.setVisibility(8);
            return;
        }
        int iK = walletMerchantPayUI.f148288i.k(charSequence, walletMerchantPayUI.N, i18);
        if (iK == 0) {
            walletMerchantPayUI.f148283J.setVisibility(8);
            return;
        }
        walletMerchantPayUI.f148283J.setVisibility(0);
        walletMerchantPayUI.M.setText(com.tencent.mm.wallet_core.model.b2.a(i17));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) walletMerchantPayUI.L.getLayoutParams();
        layoutParams.leftMargin = iK;
        walletMerchantPayUI.L.setLayoutParams(layoutParams);
    }
}
