package x0;

import j1.d5;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k2 implements e2, d2 {

    /* renamed from: a, reason: collision with root package name */
    public final d5 f418821a;

    /* renamed from: b, reason: collision with root package name */
    public p2 f418822b;

    public k2(d5 scrollLogic) {
        kotlin.jvm.internal.o.g(scrollLogic, "scrollLogic");
        this.f418821a = scrollLogic;
        this.f418822b = d3.f418700a;
    }

    @Override // x0.d2
    public void a(float f16, long j16) {
        m3 m3Var = (m3) this.f418821a.getValue();
        m3Var.a(this.f418822b, m3Var.e(f16), new z1.e(j16), 1);
    }

    @Override // x0.e2
    public Object b(w0.k2 k2Var, di5.p pVar, Continuation continuation) {
        Object objA = ((m3) this.f418821a.getValue()).f418870d.a(k2Var, new j2(this, pVar, null), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
