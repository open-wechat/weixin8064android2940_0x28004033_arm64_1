package lk5;

import kk5.b2;
import kk5.d3;
import kk5.o0;
import kk5.v2;
import kk5.w1;

/* loaded from: classes14.dex */
public final class c extends w1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f298609a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v2 f298610b;

    public c(d dVar, v2 v2Var) {
        this.f298609a = dVar;
        this.f298610b = v2Var;
    }

    @Override // kk5.a2
    public nk5.j a(b2 state, nk5.i type) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(type, "type");
        d dVar = this.f298609a;
        Object objC0 = dVar.c0(type);
        kotlin.jvm.internal.o.e(objC0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
        d3 d3Var = d3.f291134f;
        o0 o0VarI = this.f298610b.i((o0) objC0, d3Var);
        kotlin.jvm.internal.o.f(o0VarI, "safeSubstitute(...)");
        nk5.j jVarP0 = dVar.p0(o0VarI);
        kotlin.jvm.internal.o.d(jVarP0);
        return jVarP0;
    }
}
