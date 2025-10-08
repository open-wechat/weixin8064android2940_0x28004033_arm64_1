package a5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i0 extends vh5.l implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ k0 f1056d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(k0 k0Var, Continuation continuation) {
        super(3, continuation);
        this.f1056d = k0Var;
    }

    @Override // di5.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        kotlinx.coroutines.flow.k create = (kotlinx.coroutines.flow.k) obj;
        Continuation continuation = (Continuation) obj3;
        kotlin.jvm.internal.o.g(create, "$this$create");
        kotlin.jvm.internal.o.g(continuation, "continuation");
        i0 i0Var = new i0(this.f1056d, continuation);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k0.a(this.f1056d);
        return oh5.f0.f319900a;
    }
}
