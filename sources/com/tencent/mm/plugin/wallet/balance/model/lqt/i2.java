package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.ya5;

/* loaded from: classes10.dex */
public class i2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f167632a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v2 f167633b;

    public i2(v2 v2Var, String str) {
        this.f167633b = v2Var;
        this.f167632a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ya5 ya5Var = (ya5) obj;
        v2 v2Var = this.f167633b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "%s doRedeemFund finish: %s", Integer.valueOf(v2Var.hashCode()), ya5Var);
        v2Var.f167703b.hideLoading();
        v2Var.d(this.f167632a);
        e65.b bVar = v2Var.f167713l;
        if (bVar == null) {
            return null;
        }
        bVar.c(ya5Var);
        return null;
    }
}
