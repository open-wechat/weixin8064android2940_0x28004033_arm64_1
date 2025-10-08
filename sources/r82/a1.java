package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f343131d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343132e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343132e = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a1 a1Var = new a1(this.f343132e, continuation);
        a1Var.f343131d = obj;
        return a1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a1 a1Var = (a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f343131d;
        o2 o2Var = this.f343132e;
        o2Var.K = kotlinx.coroutines.l.d(x0Var, null, null, new z0(o2Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
