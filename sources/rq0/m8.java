package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348146d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(y8 y8Var, Continuation continuation) {
        super(2, continuation);
        this.f348146d = y8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m8(this.f348146d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        m8 m8Var = (m8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y8 y8Var = this.f348146d;
        kotlinx.coroutines.l.e(y8Var.f348522x, new l8(y8Var, null));
        return oh5.f0.f319900a;
    }
}
