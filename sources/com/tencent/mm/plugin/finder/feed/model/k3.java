package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class k3 implements g32.k3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pj0.r f102237e;

    public k3(com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, pj0.r rVar) {
        this.f102236d = n0Var;
        this.f102237e = rVar;
    }

    @Override // g32.k3
    public void a(e info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        boolean z16 = info.f101930h != 0;
        j3 j3Var = new j3(info.f101923a, info.f101924b, info.f101925c, 0);
        j3Var.setIncrementList(info.f101927e);
        j3Var.setPullType(i16);
        j3Var.setLastBuffer(info.f101936n);
        j3Var.setHasMore(z16);
        this.f102236d.onFetchDone(j3Var);
        this.f102237e.b(pj0.u.f327774f);
    }
}
