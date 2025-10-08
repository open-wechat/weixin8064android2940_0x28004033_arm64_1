package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f282493e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(z7 z7Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f282492d = z7Var;
        this.f282493e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c4(this.f282492d, this.f282493e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c4 c4Var = (c4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        z7 z7Var = this.f282492d;
        String str = this.f282493e;
        ReentrantLock reentrantLock = z7.P1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "onPause. state: " + z7Var.f283111s, null);
        ReentrantLock reentrantLock2 = z7Var.f283113t;
        reentrantLock2.lock();
        try {
            switch (z7Var.f283111s.ordinal()) {
                case 0:
                case 3:
                case 4:
                case 14:
                case 15:
                case 16:
                case 17:
                    reentrantLock2.unlock();
                    return oh5.f0.f319900a;
                case 1:
                    kotlinx.coroutines.l.f(null, new t0(z7Var, null), 1, null);
                    break;
                case 5:
                    kotlinx.coroutines.l.f(null, new u0(z7Var, null), 1, null);
                    break;
                case 6:
                    kotlinx.coroutines.l.f(null, new w0(z7Var, null), 1, null);
                    break;
                case 7:
                    kotlinx.coroutines.l.f(null, new v0(z7Var, null), 1, null);
                    break;
                case 8:
                    kotlinx.coroutines.l.f(null, new x0(z7Var, null), 1, null);
                    break;
                case 9:
                    kotlinx.coroutines.l.f(null, new y0(z7Var, null), 1, null);
                    break;
                case 10:
                    kotlinx.coroutines.l.f(null, new z0(z7Var, null), 1, null);
                    break;
                case 11:
                    kotlinx.coroutines.l.f(null, new a1(z7Var, null), 1, null);
                    break;
                case 12:
                    kotlinx.coroutines.l.f(null, new b1(z7Var, null), 1, null);
                    z7Var.Q(str, false);
                    break;
                case 13:
                    kotlinx.coroutines.l.f(null, new r0(z7Var, null), 1, null);
                    break;
            }
            z7Var.j0(v.f282945g);
            z7Var.f283115u = kotlinx.coroutines.l.d(z7Var.I, null, null, new s0(z7Var, null), 3, null);
            reentrantLock2.unlock();
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            reentrantLock2.unlock();
            throw th6;
        }
    }
}
