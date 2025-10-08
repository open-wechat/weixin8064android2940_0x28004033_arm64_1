package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.g35;

/* loaded from: classes10.dex */
public class o2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2 f167675a;

    public o2(v2 v2Var) {
        this.f167675a = v2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        g35 g35Var = (g35) obj;
        String str = g35Var.f399595g;
        v2 v2Var = this.f167675a;
        v2Var.f167704c = str;
        v2Var.f167703b.hideLoading();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "get tradeNo: %s", v2Var.f167704c);
        return g35Var;
    }
}
