package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI;

/* loaded from: classes10.dex */
public class h7 implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI.AnonymousClass42 f168181d;

    public h7(WalletLqtSaveFetchUI.AnonymousClass42 anonymousClass42) {
        this.f168181d = anonymousClass42;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        com.tencent.mm.plugin.wallet_core.utils.x xVar = (com.tencent.mm.plugin.wallet_core.utils.x) obj;
        long jLongValue = ((Long) obj2).longValue();
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = WalletLqtSaveFetchUI.this;
        long j16 = walletLqtSaveFetchUI.f168059y1;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (jLongValue != j16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletLqtSaveFetchUI", "unexpected halfpage callback", null);
        } else {
            walletLqtSaveFetchUI.f168059y1 = 0L;
            if (xVar == com.tencent.mm.plugin.wallet_core.utils.x.f170962f) {
                walletLqtSaveFetchUI.f168029f.a();
            } else if (xVar == com.tencent.mm.plugin.wallet_core.utils.x.f170963g) {
                walletLqtSaveFetchUI.finish();
            }
        }
        return f0Var;
    }
}
