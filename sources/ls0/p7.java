package ls0;

import com.tencent.maas.camstudio.MJCamSession;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q9 f299917e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(q9 q9Var, Continuation continuation) {
        super(2, continuation);
        this.f299917e = q9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p7(this.f299917e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299916d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "beginAdjustSpatialDesc", null);
            q9 q9Var = this.f299917e;
            ReentrantReadWriteLock.ReadLock readLock = q9Var.f299955n;
            kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
            readLock.lock();
            try {
                if (q9.a(q9Var)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasSafeCamSession", "beginAdjustSpatialDesc>> when call is release", null);
                    return null;
                }
                readLock.unlock();
                MJCamSession mJCamSession = q9Var.f299954m;
                if (mJCamSession == null) {
                    return null;
                }
                this.f299916d = 1;
                th5.n nVar = new th5.n(uh5.f.b(this));
                mJCamSession.a(new o7(new g(nVar, "1055", System.currentTimeMillis())));
                obj = nVar.a();
                uh5.a aVar2 = uh5.a.f373049d;
                if (obj == aVar) {
                    return aVar;
                }
            } finally {
                readLock.unlock();
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
