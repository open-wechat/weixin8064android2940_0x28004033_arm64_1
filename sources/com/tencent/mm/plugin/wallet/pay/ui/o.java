package com.tencent.mm.plugin.wallet.pay.ui;

import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.ui.m8;

/* loaded from: classes10.dex */
public class o implements m8 {

    /* renamed from: a */
    public final /* synthetic */ WalletLoanRepaymentUI f168778a;

    public o(WalletLoanRepaymentUI walletLoanRepaymentUI) {
        this.f168778a = walletLoanRepaymentUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.m8
    public void a(String str, FavorPayInfo favorPayInfo, boolean z16) {
        WalletLoanRepaymentUI walletLoanRepaymentUI = this.f168778a;
        walletLoanRepaymentUI.f168666t = str;
        walletLoanRepaymentUI.doSceneProgress(new jf4.y(walletLoanRepaymentUI.f168666t, walletLoanRepaymentUI.f168665s));
    }
}
