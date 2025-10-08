package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class a9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Object f101837d;

    /* renamed from: e */
    public final /* synthetic */ b9 f101838e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f101839f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(Object obj, b9 b9Var, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var) {
        super(1);
        this.f101837d = obj;
        this.f101838e = b9Var;
        this.f101839f = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        Object obj2 = this.f101837d;
        if (obj2 instanceof f9) {
            z8 z8Var = new z8(this.f101839f, task);
            b9 b9Var = this.f101838e;
            b9Var.f101861d = z8Var;
            if (obj2 instanceof e9) {
                com.tencent.mm.sdk.platformtools.m2.j(b9Var.getTAG(), "fetch requestType is Refresh", null);
            } else if (obj2 instanceof d9) {
                com.tencent.mm.sdk.platformtools.m2.j(b9Var.getTAG(), "fetch requestType is LoadMore", null);
            }
            f9 f9Var = (f9) obj2;
            f9Var.a();
            b9Var.f101862e.add(f9Var.f102002b);
        }
        return oh5.f0.f319900a;
    }
}
