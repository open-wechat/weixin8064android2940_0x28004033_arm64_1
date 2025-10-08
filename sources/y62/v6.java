package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.kw1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class v6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f431966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kw1 f431967e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xa1 f431968f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(j7 j7Var, kw1 kw1Var, xa1 xa1Var, Continuation continuation) {
        super(2, continuation);
        this.f431966d = j7Var;
        this.f431967e = kw1Var;
        this.f431968f = xa1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v6(this.f431966d, this.f431967e, this.f431968f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v6 v6Var = (v6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
        kotlinx.coroutines.z0 z0Var = kotlinx.coroutines.z0.UNDISPATCHED;
        xa1 xa1Var = this.f431968f;
        kw1 kw1Var = this.f431967e;
        j7 j7Var = this.f431966d;
        ld2.u.b(j7Var, o0Var, z0Var, new u6(kw1Var, xa1Var, j7Var, null));
        return oh5.f0.f319900a;
    }
}
