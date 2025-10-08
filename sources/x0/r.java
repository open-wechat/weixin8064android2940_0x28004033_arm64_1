package x0;

import j1.p4;
import j1.r4;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r implements f3 {

    /* renamed from: a, reason: collision with root package name */
    public final di5.l f418921a;

    /* renamed from: b, reason: collision with root package name */
    public final p2 f418922b;

    /* renamed from: c, reason: collision with root package name */
    public final w0.n2 f418923c;

    /* renamed from: d, reason: collision with root package name */
    public final j1.u2 f418924d;

    public r(di5.l onDelta) {
        kotlin.jvm.internal.o.g(onDelta, "onDelta");
        this.f418921a = onDelta;
        this.f418922b = new q(this);
        this.f418923c = new w0.n2();
        this.f418924d = r4.c(Boolean.FALSE, null, 2, null);
    }

    @Override // x0.f3
    public Object a(w0.k2 k2Var, di5.p pVar, Continuation continuation) {
        Object objF = kotlinx.coroutines.y0.f(new p(this, k2Var, pVar, null), continuation);
        return objF == uh5.a.f373049d ? objF : oh5.f0.f319900a;
    }

    @Override // x0.f3
    public boolean b() {
        return ((Boolean) ((p4) this.f418924d).getValue()).booleanValue();
    }

    @Override // x0.f3
    public float c(float f16) {
        return ((Number) this.f418921a.invoke(Float.valueOf(f16))).floatValue();
    }
}
