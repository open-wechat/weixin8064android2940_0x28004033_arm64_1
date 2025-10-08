package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes10.dex */
public class m2 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2 f167667a;

    public m2(v2 v2Var) {
        this.f167667a = v2Var;
    }

    @Override // e65.e
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "onInterrupt %s", obj);
        this.f167667a.f167703b.hideLoading();
        e65.u.b().a(obj);
    }
}
