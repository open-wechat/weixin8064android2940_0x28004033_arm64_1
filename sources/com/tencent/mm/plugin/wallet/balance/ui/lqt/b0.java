package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import wq4.wp4;

/* loaded from: classes8.dex */
public class b0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ Dialog f168082a;

    /* renamed from: b */
    public final /* synthetic */ WalletLqtBalanceAutoTransferUI f168083b;

    public b0(WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI, Dialog dialog) {
        this.f168083b = walletLqtBalanceAutoTransferUI;
        this.f168082a = dialog;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "open back: %s, %s, %s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66520a));
        Dialog dialog = this.f168082a;
        if (dialog != null) {
            dialog.dismiss();
        }
        int i16 = fVar.f66520a;
        WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI = this.f168083b;
        if (i16 != 0 || fVar.f66521b != 0) {
            walletLqtBalanceAutoTransferUI.f167904e.setCheck(false);
            com.tencent.mm.wallet_core.ui.r1.M(walletLqtBalanceAutoTransferUI.getContext(), fVar.f66522c);
            return null;
        }
        if (((wp4) fVar.f66523d).f413604d == 0) {
            walletLqtBalanceAutoTransferUI.f167904e.setCheck(true);
            walletLqtBalanceAutoTransferUI.P6();
            return null;
        }
        walletLqtBalanceAutoTransferUI.f167904e.setCheck(false);
        com.tencent.mm.wallet_core.ui.r1.O(walletLqtBalanceAutoTransferUI.getContext(), ((wp4) fVar.f66523d).f413605e);
        return null;
    }
}
