package js0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class z7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rr4.e f283837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(rr4.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f283837d = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z7(this.f283837d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z7 z7Var = (z7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f283837d.a(null);
        return oh5.f0.f319900a;
    }
}
