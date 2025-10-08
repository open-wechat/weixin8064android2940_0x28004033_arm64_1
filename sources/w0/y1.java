package w0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class y1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f388093d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(r2 r2Var, Continuation continuation) {
        super(2, continuation);
        this.f388093d = r2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y1(this.f388093d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y1 y1Var = (y1) create((oh5.f0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((t2) this.f388093d).f388053a.update();
        return oh5.f0.f319900a;
    }
}
