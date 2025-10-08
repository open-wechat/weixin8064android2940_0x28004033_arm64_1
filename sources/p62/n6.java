package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f324988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324989e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(l8 l8Var, Continuation continuation) {
        super(2, continuation);
        this.f324989e = l8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n6 n6Var = new n6(this.f324989e, continuation);
        n6Var.f324988d = obj;
        return n6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n6 n6Var = (n6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f324988d;
        l8 l8Var = this.f324989e;
        l8Var.k4(true, new l6(kotlinx.coroutines.l.d(x0Var, null, null, new m6(l8Var, null), 3, null)));
        return oh5.f0.f319900a;
    }
}
