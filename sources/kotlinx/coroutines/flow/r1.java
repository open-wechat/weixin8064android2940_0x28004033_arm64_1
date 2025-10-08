package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f293030d;

    public r1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r1 r1Var = new r1(continuation);
        r1Var.f293030d = ((Number) obj).intValue();
        return r1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(this.f293030d > 0);
    }
}
