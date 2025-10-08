package kp0;

import cp0.i1;

/* loaded from: classes6.dex */
public final class d extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f293385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f293386e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f293387f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.j0 f293388g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f0 f0Var, i1 i1Var, pq0.a0 a0Var, pq0.j0 j0Var) {
        super(2);
        this.f293385d = f0Var;
        this.f293386e = i1Var;
        this.f293387f = a0Var;
        this.f293388g = j0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r transitionInfo = (r) obj;
        kotlin.jvm.internal.o.g(transitionInfo, "transitionInfo");
        kotlin.jvm.internal.o.g((pq0.j0) obj2, "<anonymous parameter 1>");
        this.f293385d.J();
        kotlinx.coroutines.l.d(this.f293386e.getMainScope(), null, null, new c(this.f293386e, transitionInfo, this.f293387f, this.f293388g, this.f293385d, null), 3, null);
        return oh5.f0.f319900a;
    }
}
