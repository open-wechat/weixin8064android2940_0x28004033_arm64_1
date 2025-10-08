package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class s2 implements e65.e {

    /* renamed from: a */
    public final /* synthetic */ v2 f167689a;

    public s2(v2 v2Var) {
        this.f167689a = v2Var;
    }

    @Override // e65.e
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "doQueryPurchaseResult interrupt: %s", obj);
        v2 v2Var = this.f167689a;
        v2Var.f167703b.hideLoading();
        WalletBaseUI walletBaseUI = v2Var.f167703b;
        if (walletBaseUI instanceof WalletLqtSaveFetchUI) {
            ((WalletLqtSaveFetchUI) walletBaseUI).f168043r1 = false;
            x3.i(((WalletLqtSaveFetchUI) walletBaseUI).I1, 300L);
        }
        e65.b bVar = v2Var.f167713l;
        if (bVar != null) {
            bVar.a(obj);
        }
    }
}
