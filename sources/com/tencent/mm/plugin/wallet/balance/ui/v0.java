package com.tencent.mm.plugin.wallet.balance.ui;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.k13;

/* loaded from: classes10.dex */
public class v0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceManagerUI f168501a;

    public v0(WalletBalanceManagerUI walletBalanceManagerUI) {
        this.f168501a = walletBalanceManagerUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.WalletBalanceManagerUI", "errCode: %s, errType: %s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a));
        int i16 = fVar.f66520a;
        WalletBalanceManagerUI walletBalanceManagerUI = this.f168501a;
        if (i16 == 0 && fVar.f66521b == 0) {
            wq4.v1 v1Var = ((k13) fVar.f66523d).f402802d;
            int i17 = WalletBalanceManagerUI.B;
            walletBalanceManagerUI.getClass();
            walletBalanceManagerUI.M6();
        }
        walletBalanceManagerUI.f167788t = null;
        return null;
    }
}
