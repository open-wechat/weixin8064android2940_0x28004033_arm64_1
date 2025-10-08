package kp0;

import com.tencent.maas.model.time.MJTimeRange;
import cp0.i1;
import rq0.y8;

/* loaded from: classes6.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f293400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f293401e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i1 i1Var, pq0.a0 a0Var) {
        super(0);
        this.f293400d = i1Var;
        this.f293401e = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        i1 i1Var = this.f293400d;
        y8 y8VarG3 = i1Var.G3();
        y8VarG3.getClass();
        MJTimeRange PositiveInfiniteTimeRange = MJTimeRange.PositiveInfiniteTimeRange;
        kotlin.jvm.internal.o.f(PositiveInfiniteTimeRange, "PositiveInfiniteTimeRange");
        y8VarG3.g4(PositiveInfiniteTimeRange, true);
        i1Var.G3().I = -1;
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new g(i1Var, null), 3, null);
        pq0.i0.m(this.f293401e);
        i1Var.p4();
        i1Var.E = null;
        return oh5.f0.f319900a;
    }
}
