package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.qi4;
import wq4.uk0;

/* loaded from: classes10.dex */
public class d7 implements com.tencent.mm.plugin.wallet.balance.model.lqt.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168132a;

    public d7(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168132a = walletLqtSaveFetchUI;
    }

    public void a(boolean z16, String str) throws Throwable {
        boolean z17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "cache updated show Error:" + z16 + " errMsg:" + str, null);
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168132a;
        if (walletLqtSaveFetchUI.T != 2) {
            z17 = true;
        } else {
            if (z16) {
                walletLqtSaveFetchUI.g7(str);
            } else {
                Bankcard bankcardB = com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q.b(false);
                walletLqtSaveFetchUI.V = bankcardB;
                if (bankcardB == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "mDefaultBankcard is null!!!", null);
                    walletLqtSaveFetchUI.g7("");
                }
                z17 = true;
            }
            z17 = false;
        }
        if (z17) {
            WalletLqtSaveFetchUI.P6(walletLqtSaveFetchUI);
            walletLqtSaveFetchUI.hideLoading();
            walletLqtSaveFetchUI.k7();
            walletLqtSaveFetchUI.getClass();
            uk0 uk0Var = com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q.f167659n;
            if (uk0Var != null) {
                walletLqtSaveFetchUI.f168033l1 = uk0Var.f411696e == 1;
                if (uk0Var.f411697f == 1 && !walletLqtSaveFetchUI.f168047t1) {
                    walletLqtSaveFetchUI.d7(null, -1);
                    walletLqtSaveFetchUI.f168047t1 = true;
                }
                qi4 qi4Var = uk0Var.f411695d;
                if (qi4Var != null && !x8.K0(qi4Var.f408295d)) {
                    walletLqtSaveFetchUI.P.setVisibility(0);
                    walletLqtSaveFetchUI.P.setText(uk0Var.f411695d.f408295d);
                    if (!x8.K0(uk0Var.f411695d.f408297f)) {
                        walletLqtSaveFetchUI.P.setOnClickListener(new a8(walletLqtSaveFetchUI, uk0Var));
                    }
                }
            } else {
                walletLqtSaveFetchUI.f168033l1 = false;
                walletLqtSaveFetchUI.P.setVisibility(8);
            }
            if (walletLqtSaveFetchUI.f168061z1 == 14) {
                String text = walletLqtSaveFetchUI.f168032i.getText();
                if (!x8.K0(text)) {
                    walletLqtSaveFetchUI.j7(text, true);
                }
            }
            int i16 = walletLqtSaveFetchUI.T;
            if (i16 == 1) {
                walletLqtSaveFetchUI.H.post(new m6(this));
            } else if (i16 == 2) {
                String text2 = walletLqtSaveFetchUI.f168032i.getText();
                if (x8.K0(text2)) {
                    return;
                }
                walletLqtSaveFetchUI.j7(text2, true);
            }
        }
    }
}
