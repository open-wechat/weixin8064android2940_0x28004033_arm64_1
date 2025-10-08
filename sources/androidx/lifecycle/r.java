package androidx.lifecycle;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.u2;

/* loaded from: classes4.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f7324d;

    /* renamed from: e */
    public final /* synthetic */ LifecycleCoroutineScopeImpl f7325e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl, Continuation continuation) {
        super(2, continuation);
        this.f7325e = lifecycleCoroutineScopeImpl;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        r rVar = new r(this.f7325e, completion);
        rVar.f7324d = obj;
        return rVar;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        r rVar = (r) create(obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        rVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f7324d;
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl = this.f7325e;
        if (lifecycleCoroutineScopeImpl.f7256d.b().compareTo(n.INITIALIZED) >= 0) {
            lifecycleCoroutineScopeImpl.f7256d.a(lifecycleCoroutineScopeImpl);
        } else {
            u2.c(x0Var.getF7257e(), null, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
