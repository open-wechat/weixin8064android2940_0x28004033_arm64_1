package b92;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f13360d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(c1 c1Var, Continuation continuation) {
        super(2, continuation);
        this.f13360d = c1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f13360d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t0 t0Var = (t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c1 c1Var = this.f13360d;
        c1Var.i(c1Var.f13248t);
        return oh5.f0.f319900a;
    }
}
