package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import wq4.w10;

/* loaded from: classes8.dex */
public class c0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ Dialog f168093a;

    /* renamed from: b */
    public final /* synthetic */ WalletLqtBalanceAutoTransferUI f168094b;

    public c0(WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI, Dialog dialog) {
        this.f168094b = walletLqtBalanceAutoTransferUI;
        this.f168093a = dialog;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "close back: %s, %s, %s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66520a));
        Dialog dialog = this.f168093a;
        if (dialog != null) {
            dialog.dismiss();
        }
        int i16 = fVar.f66520a;
        WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI = this.f168094b;
        if (i16 != 0 || fVar.f66521b != 0) {
            walletLqtBalanceAutoTransferUI.f167904e.setCheck(true);
            com.tencent.mm.wallet_core.ui.r1.M(walletLqtBalanceAutoTransferUI.getContext(), fVar.f66522c);
            return null;
        }
        if (((w10) fVar.f66523d).f413057d == 0) {
            walletLqtBalanceAutoTransferUI.f167904e.setCheck(false);
            walletLqtBalanceAutoTransferUI.L6();
            return null;
        }
        walletLqtBalanceAutoTransferUI.f167904e.setCheck(true);
        com.tencent.mm.wallet_core.ui.r1.O(walletLqtBalanceAutoTransferUI.getContext(), ((w10) fVar.f66523d).f413058e);
        return null;
    }
}
