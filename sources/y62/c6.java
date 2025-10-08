package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f430355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j7 f430356e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(m82.h hVar, Continuation continuation, j7 j7Var) {
        super(2, continuation);
        this.f430355d = hVar;
        this.f430356e = j7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c6(this.f430355d, continuation, this.f430356e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c6 c6Var = (c6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f430356e.a4(y5.f432236m);
        return oh5.f0.f319900a;
    }
}
