package w0;

import j1.g5;
import j1.r4;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m3 implements x0.f3 {

    /* renamed from: f, reason: collision with root package name */
    public static final s1.x f387981f = s1.b0.a(j3.f387946d, k3.f387957d);

    /* renamed from: a, reason: collision with root package name */
    public final j1.u2 f387982a;

    /* renamed from: b, reason: collision with root package name */
    public final y0.o f387983b;

    /* renamed from: c, reason: collision with root package name */
    public final j1.u2 f387984c;

    /* renamed from: d, reason: collision with root package name */
    public float f387985d;

    /* renamed from: e, reason: collision with root package name */
    public final x0.f3 f387986e;

    public m3(int i16) {
        Integer numValueOf = Integer.valueOf(i16);
        g5 g5Var = g5.f275617a;
        this.f387982a = r4.b(numValueOf, g5Var);
        this.f387983b = new y0.p();
        this.f387984c = r4.b(Integer.MAX_VALUE, g5Var);
        this.f387986e = new x0.r(new l3(this));
    }

    @Override // x0.f3
    public Object a(k2 k2Var, di5.p pVar, Continuation continuation) {
        Object objA = ((x0.r) this.f387986e).a(k2Var, pVar, continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    @Override // x0.f3
    public boolean b() {
        return ((x0.r) this.f387986e).b();
    }

    @Override // x0.f3
    public float c(float f16) {
        return ((x0.r) this.f387986e).c(f16);
    }

    public final int d() {
        return ((Number) this.f387982a.getValue()).intValue();
    }
}
