package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class w1 implements e2, d2 {

    /* renamed from: a, reason: collision with root package name */
    public final n1 f419007a;

    /* renamed from: b, reason: collision with root package name */
    public u0 f419008b;

    public w1(n1 origin) {
        kotlin.jvm.internal.o.g(origin, "origin");
        this.f419007a = origin;
    }

    @Override // x0.d2
    public void a(float f16, long j16) {
        u0 u0Var = this.f419008b;
        if (u0Var != null) {
            ((j) u0Var).f418787a.f418808a.invoke(Float.valueOf(f16));
        }
    }

    @Override // x0.e2
    public Object b(w0.k2 k2Var, di5.p pVar, Continuation continuation) {
        v1 v1Var = new v1(this, pVar, null);
        k kVar = (k) this.f419007a;
        kVar.getClass();
        Object objF = kotlinx.coroutines.y0.f(new i(kVar, k2Var, v1Var, null), continuation);
        uh5.a aVar = uh5.a.f373049d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (objF != aVar) {
            objF = f0Var;
        }
        return objF == aVar ? objF : f0Var;
    }
}
