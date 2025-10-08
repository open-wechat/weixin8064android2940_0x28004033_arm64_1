package com.tencent.mm.plugin.finder.feed.model;

import wq4.al2;
import wq4.p11;
import wq4.x71;

/* loaded from: classes2.dex */
public final class g8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j8 f102023d;

    /* renamed from: e */
    public final /* synthetic */ FinderTimelineFeedLoader f102024e;

    /* renamed from: f */
    public final /* synthetic */ Object f102025f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102026g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(j8 j8Var, FinderTimelineFeedLoader finderTimelineFeedLoader, Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var) {
        super(1);
        this.f102023d = j8Var;
        this.f102024e = finderTimelineFeedLoader;
        this.f102025f = obj;
        this.f102026g = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102024e;
        al2 contextObj = finderTimelineFeedLoader.getContextObj();
        com.tencent.mm.protobuf.g lastBuffer = finderTimelineFeedLoader.getLastBuffer();
        int i16 = ((p8) this.f102025f).f102397a;
        j8 j8Var = this.f102023d;
        j8Var.getClass();
        p11 p11Var = new p11();
        p11Var.set(1, g32.i4.f235504a.b(16579, contextObj));
        p11Var.set(2, lastBuffer);
        p11Var.set(3, xm2.i4.f424949a.d());
        p11Var.set(4, Integer.valueOf(i16));
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        to2.c0 c0Var = (to2.c0) c1VarA;
        oh5.l lVarC3 = c0Var.C3();
        long jD3 = c0Var.D3();
        to2.v vVarB3 = c0Var.B3();
        x71 x71Var = new x71();
        x71Var.set(0, Float.valueOf(vVarB3.f366385a));
        x71Var.set(1, Float.valueOf(vVarB3.f366386b));
        long j16 = 1000;
        x71Var.set(2, Integer.valueOf((int) (vVarB3.f366387c / j16)));
        p11Var.set(5, x71Var);
        x71 x71Var2 = new x71();
        x71Var2.set(0, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        x71Var2.set(1, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        x71Var2.set(2, Integer.valueOf((int) (jD3 / j16)));
        p11Var.set(6, x71Var2);
        kotlinx.coroutines.l.d((kotlinx.coroutines.x0) ((oh5.n) j8Var.f102227i).getValue(), null, null, new f8(this.f102023d, this.f102025f, p11Var, this.f102026g, task, null), 3, null);
        return oh5.f0.f319900a;
    }
}
