package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f343320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343321e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343321e = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u0 u0Var = new u0(this.f343321e, continuation);
        u0Var.f343320d = obj;
        return u0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u0 u0Var = (u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f343320d;
        o2 o2Var = this.f343321e;
        o2Var.F = kotlinx.coroutines.l.d(x0Var, null, null, new t0(o2Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
