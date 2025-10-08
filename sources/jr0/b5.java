package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f282467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282468e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b5 b5Var = new b5(this.f282468e, continuation);
        b5Var.f282467d = obj;
        return b5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f282467d;
        z7 z7Var = this.f282468e;
        ReentrantLock reentrantLock = z7Var.f283113t;
        reentrantLock.lock();
        try {
            int iOrdinal = z7Var.f283111s.ordinal();
            oh5.f0 f0Var = oh5.f0.f319900a;
            switch (iOrdinal) {
                case 0:
                    z7Var.N();
                    return f0Var;
                case 1:
                    return f0Var;
                case 2:
                    return f0Var;
                case 3:
                    kotlinx.coroutines.l.f(null, new v4(z7Var, null), 1, null);
                    break;
                case 5:
                    return f0Var;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                    z7Var.q(false, new w4(z7Var));
                    return f0Var;
                case 14:
                    kotlinx.coroutines.l.f(null, new x4(z7Var, null), 1, null);
                    z7Var.N();
                    return f0Var;
                case 15:
                case 16:
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShootComposingCorePlugin", "resumeShootingState but state is " + z7Var.f283111s, null);
                    return f0Var;
                case 17:
                    return f0Var;
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new y4(z7Var, null), 2, null);
            z7Var.j0(v.f282947i);
            z7Var.f283115u = kotlinx.coroutines.l.d(z7Var.I, null, null, new a5(z7Var, null), 3, null);
            return f0Var;
        } finally {
            reentrantLock.unlock();
        }
    }
}
