package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.u45;

/* loaded from: classes10.dex */
public class t2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ String f167695a;

    /* renamed from: b */
    public final /* synthetic */ v2 f167696b;

    public t2(v2 v2Var, String str) {
        this.f167696b = v2Var;
        this.f167695a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        u45 u45Var = (u45) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "doQueryPurchaseResult finish: %s", u45Var);
        v2 v2Var = this.f167696b;
        v2Var.f167703b.hideLoading();
        v2Var.d(this.f167695a);
        e65.b bVar = v2Var.f167713l;
        if (bVar == null) {
            return null;
        }
        bVar.c(u45Var);
        return null;
    }
}
