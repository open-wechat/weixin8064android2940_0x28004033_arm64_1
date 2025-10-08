package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import wq4.mc;

/* loaded from: classes10.dex */
public class o7 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f168290a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168291b;

    public o7(WalletLqtSaveFetchUI walletLqtSaveFetchUI, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f168291b = walletLqtSaveFetchUI;
        this.f168290a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        mc mcVar = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "click fetch", null);
        int i16 = WalletLqtSaveFetchUI.L1;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168291b;
        walletLqtSaveFetchUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "beginSlowRedeemProcess()", null);
        int iZ6 = walletLqtSaveFetchUI.Z6(walletLqtSaveFetchUI.f168032i.getText(), "100");
        if (iZ6 > 0) {
            walletLqtSaveFetchUI.hideWcKb();
            if (walletLqtSaveFetchUI.T == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "click fetch lqt", null);
                if (!walletLqtSaveFetchUI.h7(com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q.f167658m)) {
                    Bankcard bankcard = walletLqtSaveFetchUI.V;
                    if (bankcard != null && !bankcard.E0()) {
                        mcVar = new mc();
                        Bankcard bankcard2 = walletLqtSaveFetchUI.V;
                        mcVar.f404831f = bankcard2.field_bankName;
                        mcVar.f404830e = bankcard2.field_bankcardType;
                        mcVar.f404829d = bankcard2.field_bindSerial;
                        mcVar.f404832g = bankcard2.field_bankcardTail;
                    }
                    com.tencent.mm.plugin.wallet.balance.model.lqt.w2 w2Var = walletLqtSaveFetchUI.f168030g.f167592c;
                    int i17 = walletLqtSaveFetchUI.f168038p0;
                    w2Var.getClass();
                    ((e65.q) ((e65.q) e65.u.h(Integer.valueOf(iZ6), Integer.valueOf(i17), 1, mcVar)).u(w2Var).s(new u7(walletLqtSaveFetchUI, iZ6))).p(new t7(walletLqtSaveFetchUI));
                }
            }
        }
        this.f168290a.z();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, 6);
    }
}
