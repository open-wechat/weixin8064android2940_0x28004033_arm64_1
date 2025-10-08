package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f292875d;

    public c3(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c3 c3Var = new c3(continuation);
        c3Var.f292875d = obj;
        return c3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c3) create((s2) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(((s2) this.f292875d) != s2.START);
    }
}
