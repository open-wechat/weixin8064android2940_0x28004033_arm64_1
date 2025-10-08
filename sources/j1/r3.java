package j1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f275781d;

    public r3(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r3 r3Var = new r3(continuation);
        r3Var.f275781d = obj;
        return r3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r3) create((n3) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(((n3) this.f275781d) == n3.ShutDown);
    }
}
