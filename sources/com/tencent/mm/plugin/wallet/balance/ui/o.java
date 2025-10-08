package com.tencent.mm.plugin.wallet.balance.ui;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f168466d;

    public o(WalletBalanceFetchUI walletBalanceFetchUI) {
        this.f168466d = walletBalanceFetchUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = WalletBalanceFetchUI.X;
        WalletBalanceFetchUI walletBalanceFetchUI = this.f168466d;
        walletBalanceFetchUI.getClass();
        m2.j("MicroMsg.WalletBalanceFetchUI", "do get free fee", null);
        if (walletBalanceFetchUI.f167757f == null) {
            return;
        }
        if (walletBalanceFetchUI.N != null) {
            m2.j("MicroMsg.WalletBalanceFetchUI", "cancel prev cgi", null);
            walletBalanceFetchUI.N.e();
        }
        long jL0 = com.tencent.mm.wallet_core.ui.r1.l0("" + walletBalanceFetchUI.f167758g, "100");
        Bankcard bankcard = walletBalanceFetchUI.f167757f;
        ie4.b bVar = new ie4.b(jL0, bankcard.field_bankcardType, bankcard.field_bindSerial);
        walletBalanceFetchUI.N = bVar;
        bVar.j().s(new q(walletBalanceFetchUI));
    }
}
