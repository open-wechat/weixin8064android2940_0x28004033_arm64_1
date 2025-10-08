package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f101901d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f101902e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLbsLoader f101903f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f101904g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(e3 e3Var, Object obj, FinderLbsLoader finderLbsLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var) {
        super(1);
        this.f101901d = e3Var;
        this.f101902e = obj;
        this.f101903f = finderLbsLoader;
        this.f101904g = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        e3 e3Var = this.f101901d;
        String tag = e3Var.getTAG();
        StringBuilder sb6 = new StringBuilder("[call] pullType=");
        a3 request = (a3) this.f101902e;
        sb6.append(request.f101825a);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        h32.b0 b0Var = e3Var.f101952e;
        kotlin.jvm.internal.o.d(b0Var);
        b3 b3Var = new b3(e3Var, this.f101903f, this.f101904g, task);
        int i16 = request.f101825a;
        c3 c3Var = new c3(e3Var, task);
        kotlin.jvm.internal.o.g(request, "request");
        h32.w wVar = b0Var.f258700i;
        int i17 = wVar.f258830a;
        c65.c cVar = b0Var.f258701m;
        if (i17 == 1) {
            new g32.z0(i16 == 2 ? wVar.f258831b : null, new h32.x(b0Var, b3Var, c3Var), i16, c3Var, b0Var.f258699h).j().m(cVar);
        } else {
            h32.a0 a0Var = new h32.a0(b0Var, i16, b3Var);
            if (i17 == 2) {
                new g32.m3(new h32.z(b0Var, a0Var), i16, b0Var.f258698g, c3Var, wVar.f258832c, false, b0Var.f258699h).j().m(cVar);
            } else {
                h32.b0.l0(b0Var, a0Var, b0Var.f258703o, i16, null, false, b0Var.f258704p, null, 64, null);
                b0Var.f258703o = false;
            }
        }
        return oh5.f0.f319900a;
    }
}
