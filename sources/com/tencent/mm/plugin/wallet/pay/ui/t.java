package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;
import pb0.a3;
import rf4.t1;

/* loaded from: classes10.dex */
public class t implements com.tencent.mm.wallet_core.g {

    /* renamed from: a */
    public final /* synthetic */ WalletLoanRepaymentUI f168792a;

    public t(WalletLoanRepaymentUI walletLoanRepaymentUI) {
        this.f168792a = walletLoanRepaymentUI;
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        WalletLoanRepaymentUI walletLoanRepaymentUI = this.f168792a;
        if (i16 == -1) {
            walletLoanRepaymentUI.doSceneProgress(new qe4.c(walletLoanRepaymentUI.f168665s), true);
        } else {
            t1 t1VarIa = ((a3) bv4.n0.c(a3.class)).Ia();
            if (t1VarIa.c()) {
                Bankcard bankcardB = t1VarIa.b();
                if (bankcardB == null || !x8.K0(bankcardB.field_forbidWord)) {
                    int i17 = WalletLoanRepaymentUI.f168653x;
                    walletLoanRepaymentUI.M6();
                } else {
                    walletLoanRepaymentUI.N6(bankcardB, walletLoanRepaymentUI.f168663q, walletLoanRepaymentUI.f168664r);
                }
            } else {
                walletLoanRepaymentUI.setResult(0, null);
            }
        }
        return null;
    }
}
