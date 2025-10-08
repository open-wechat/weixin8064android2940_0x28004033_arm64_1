package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282894d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282894d = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s2(this.f282894d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s2 s2Var = (s2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ReentrantLock reentrantLock = z7.P1;
        this.f282894d.O();
        return oh5.f0.f319900a;
    }
}
