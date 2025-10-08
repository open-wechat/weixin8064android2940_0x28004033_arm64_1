package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f324806d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324807e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(l8 l8Var, Continuation continuation) {
        super(2, continuation);
        this.f324807e = l8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h6 h6Var = new h6(this.f324807e, continuation);
        h6Var.f324806d = obj;
        return h6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h6 h6Var = (h6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f324806d;
        l8 l8Var = this.f324807e;
        l8Var.k4(true, new f6(kotlinx.coroutines.l.d(x0Var, null, null, new g6(l8Var, null), 3, null)));
        return oh5.f0.f319900a;
    }
}
