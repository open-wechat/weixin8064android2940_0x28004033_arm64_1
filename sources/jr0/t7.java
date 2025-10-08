package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282924d = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t7(this.f282924d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t7 t7Var = (t7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        z7 z7Var = this.f282924d;
        ReentrantLock reentrantLock = z7Var.f283113t;
        reentrantLock.lock();
        try {
            kotlinx.coroutines.l.f(null, new s7(z7Var, null), 1, null);
            reentrantLock.unlock();
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }
}
