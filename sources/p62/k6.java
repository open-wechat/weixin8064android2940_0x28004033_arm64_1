package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f324889d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324890e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(l8 l8Var, Continuation continuation) {
        super(2, continuation);
        this.f324890e = l8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k6 k6Var = new k6(this.f324890e, continuation);
        k6Var.f324889d = obj;
        return k6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k6 k6Var = (k6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f324889d;
        l8 l8Var = this.f324890e;
        l8Var.k4(true, new i6(kotlinx.coroutines.l.d(x0Var, null, null, new j6(l8Var, null), 3, null)));
        return oh5.f0.f319900a;
    }
}
