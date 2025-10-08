package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import wq4.t86;

/* loaded from: classes8.dex */
public class z implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f168443a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtBalanceAutoTransferUI f168444b;

    public z(WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI, com.tencent.mm.ui.widget.picker.b0 b0Var) {
        this.f168444b = walletLqtBalanceAutoTransferUI;
        this.f168443a = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f168443a;
        b0Var.d();
        if (!z16 || b0Var.b() < 0) {
            return;
        }
        int iB = b0Var.b();
        WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI = this.f168444b;
        if (iB < walletLqtBalanceAutoTransferUI.f167914r.f403603f.size()) {
            walletLqtBalanceAutoTransferUI.f167912p = b0Var.b();
            walletLqtBalanceAutoTransferUI.f167913q = (t86) walletLqtBalanceAutoTransferUI.f167914r.f403603f.get(walletLqtBalanceAutoTransferUI.f167912p);
            walletLqtBalanceAutoTransferUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "do modify time", null);
            new com.tencent.mm.plugin.wallet.balance.model.lqt.c(walletLqtBalanceAutoTransferUI.f167913q).j().s(new d0(walletLqtBalanceAutoTransferUI, com.tencent.mm.wallet_core.ui.b2.e(walletLqtBalanceAutoTransferUI.getContext(), false, false, null)));
        }
    }
}
