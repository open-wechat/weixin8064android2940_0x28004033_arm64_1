package js0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class w7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rr4.e f283794d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(rr4.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f283794d = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w7(this.f283794d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w7 w7Var = (w7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f283794d.a(null);
        return oh5.f0.f319900a;
    }
}
