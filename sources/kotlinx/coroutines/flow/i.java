package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i implements j {

    /* renamed from: d */
    public final j f292931d;

    /* renamed from: e */
    public final di5.l f292932e;

    /* renamed from: f */
    public final di5.p f292933f;

    public i(j jVar, di5.l lVar, di5.p pVar) {
        this.f292931d = jVar;
        this.f292932e = lVar;
        this.f292933f = pVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = al5.k0.f4218a;
        Object objA = this.f292931d.a(new h(this, h0Var, kVar), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
