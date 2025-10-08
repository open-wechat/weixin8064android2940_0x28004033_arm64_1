package com.tencent.mm.plugin.remittance.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class o9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletMerchantPayUI f148555d;

    public o9(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148555d = walletMerchantPayUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        StringBuilder sb6 = new StringBuilder();
        WalletMerchantPayUI walletMerchantPayUI = this.f148555d;
        sb6.append(walletMerchantPayUI.getString(R.string.gv7));
        sb6.append(" ");
        sb6.append(walletMerchantPayUI.C);
        walletMerchantPayUI.f148285f.setText(sb6.toString());
        String str = walletMerchantPayUI.E;
        if (str == null || str.length() <= 0) {
            String str2 = walletMerchantPayUI.D;
            if (str2 != null && str2.length() > 0) {
                walletMerchantPayUI.f148286g.setText(walletMerchantPayUI.D);
            }
        } else {
            walletMerchantPayUI.f148286g.setText(walletMerchantPayUI.E);
        }
        walletMerchantPayUI.f148287h.setRoundCorner(true);
        int iD = com.tencent.mm.sdk.platformtools.j.d(walletMerchantPayUI, 36.0f);
        walletMerchantPayUI.f148287h.b(walletMerchantPayUI.F, iD, iD, -1);
    }
}
