package xq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f426637d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f426638e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(r1 r1Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426637d = r1Var;
        this.f426638e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q1(this.f426637d, this.f426638e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f426637d.f426674g = this.f426638e;
        r1 r1Var = this.f426637d;
        boolean z16 = r1Var.f426675h;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!z16) {
            js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.p6(m7Var, null), 3, null);
            return f0Var;
        }
        if (r1Var.f426674g) {
            js0.m7 m7Var2 = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new js0.z5(m7Var2, null), 3, null);
        } else {
            js0.m7 m7Var3 = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            kotlinx.coroutines.l.d(m7Var3.ga(), null, null, new js0.q6(m7Var3, null), 3, null);
        }
        this.f426637d.a(this.f426638e);
        return f0Var;
    }
}
