package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class j9 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletMerchantPayUI f148460d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9(WalletMerchantPayUI walletMerchantPayUI) {
        super(false);
        this.f148460d = walletMerchantPayUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15235, 5);
        int i16 = WalletMerchantPayUI.Y;
        WalletMerchantPayUI walletMerchantPayUI = this.f148460d;
        walletMerchantPayUI.f148301y = walletMerchantPayUI.R6();
        if (walletMerchantPayUI.f148301y <= 0.0d) {
            tw4.u7.makeText(walletMerchantPayUI.getContext(), R.string.kfm, 0).show();
            return;
        }
        walletMerchantPayUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "do place order", null);
        walletMerchantPayUI.hideWcKb();
        if (walletMerchantPayUI.f148295s) {
            walletMerchantPayUI.hideVKB();
            walletMerchantPayUI.f148294r.clearFocus();
        }
        walletMerchantPayUI.addSceneEndListener(4954);
        com.tencent.mm.plugin.remittance.model.d0 d0Var = new com.tencent.mm.plugin.remittance.model.d0(walletMerchantPayUI.f148299w, walletMerchantPayUI.f148301y, walletMerchantPayUI.f148302z, walletMerchantPayUI.G);
        d0Var.setProcessName("MerchantPay");
        walletMerchantPayUI.showLoading();
        walletMerchantPayUI.doSceneProgress(d0Var, false);
    }
}
