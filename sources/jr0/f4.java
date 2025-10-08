package jr0;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f282573e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(z7 z7Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f282572d = z7Var;
        this.f282573e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f4(this.f282572d, this.f282573e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        z7 z7Var = this.f282572d;
        ReentrantLock reentrantLock = z7Var.f283113t;
        List list = this.f282573e;
        reentrantLock.lock();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "preloadTemplate, count: " + list.size(), null);
            int iOrdinal = z7Var.f283111s.ordinal();
            oh5.f0 f0Var = oh5.f0.f319900a;
            if (iOrdinal != 0 && iOrdinal != 1) {
                switch (iOrdinal) {
                    case 14:
                    case 15:
                    case 16:
                        break;
                    default:
                        kotlinx.coroutines.l.f(null, new e4(z7Var, list, null), 1, null);
                        return f0Var;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShootComposingCorePlugin", "preloadTemplate >> but state is " + z7Var.f283111s, null);
            return f0Var;
        } finally {
            reentrantLock.unlock();
        }
    }
}
