package se2;

import wq4.tr1;

/* loaded from: classes3.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f355116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tr1 f355117e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(v0 v0Var, tr1 tr1Var) {
        super(1);
        this.f355116d = v0Var;
        this.f355117e = tr1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        v0 v0Var = this.f355116d;
        ld2.u.e(v0Var.f355132a, kotlinx.coroutines.p1.f293216c, null, new t0(v0Var, it, this.f355117e, null), 2, null);
        return oh5.f0.f319900a;
    }
}
