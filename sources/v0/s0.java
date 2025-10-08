package v0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ float f377603d;

    public s0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s0 s0Var = new s0(continuation);
        s0Var.f377603d = ((Number) obj).floatValue();
        return s0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(this.f377603d > 0.0f);
    }
}
