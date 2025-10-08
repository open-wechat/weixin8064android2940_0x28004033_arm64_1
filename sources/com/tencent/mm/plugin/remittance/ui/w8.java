package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;
import wq4.kt3;

/* loaded from: classes10.dex */
public class w8 implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.d0 f148698a;

    /* renamed from: b */
    public final /* synthetic */ WalletMerchantPayUI f148699b;

    public w8(WalletMerchantPayUI walletMerchantPayUI, com.tencent.mm.plugin.remittance.model.d0 d0Var) {
        this.f148699b = walletMerchantPayUI;
        this.f148698a = d0Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public void a(kt3 kt3Var) {
        int i16 = kt3Var.f403434e;
        WalletMerchantPayUI walletMerchantPayUI = this.f148699b;
        if (i16 == 1) {
            walletMerchantPayUI.finish();
            return;
        }
        if (i16 == 2) {
            String str = kt3Var.f403435f;
            if (str == null || str.length() <= 0) {
                walletMerchantPayUI.S6(this.f148698a);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("rawUrl", kt3Var.f403435f);
            com.tencent.mm.wallet_core.ui.r1.W(walletMerchantPayUI, intent);
        }
    }
}
