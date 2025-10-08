package ba2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f13834d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(w0 w0Var, Continuation continuation) {
        super(2, continuation);
        this.f13834d = w0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f13834d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p0 p0Var = (p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        w0 w0Var = this.f13834d;
        v72.t0 t0Var = w0Var.f13883m;
        if (t0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        t0Var.f379951c.setVisibility(0);
        v72.t0 t0Var2 = w0Var.f13883m;
        if (t0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        t0Var2.f379952d.setVisibility(8);
        v72.t0 t0Var3 = w0Var.f13883m;
        if (t0Var3 != null) {
            t0Var3.f379950b.setVisibility(8);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("uiBinding");
        throw null;
    }
}
