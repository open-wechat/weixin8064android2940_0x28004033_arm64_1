package ls0;

import com.tencent.maas.camstudio.MJCamSession;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299764d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q9 f299765e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f299766f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f299767g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(q9 q9Var, String str, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f299765e = q9Var;
        this.f299766f = str;
        this.f299767g = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k8(this.f299765e, this.f299766f, this.f299767g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299764d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q9 q9Var = this.f299765e;
            ReentrantReadWriteLock.ReadLock readLock = q9Var.f299955n;
            kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
            readLock.lock();
            try {
                MJCamSession mJCamSession = q9Var.f299954m;
                boolean zA = q9.a(q9Var);
                String str = this.f299766f;
                if (zA || mJCamSession == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasSafeCamSession", str + " >> when call is release", null);
                    return Boolean.FALSE;
                }
                readLock.unlock();
                MJCamSession mJCamSession2 = q9Var.f299954m;
                if (mJCamSession2 == null) {
                    return Boolean.FALSE;
                }
                this.f299764d = 1;
                th5.n nVar = new th5.n(uh5.f.b(this));
                this.f299767g.invoke(mJCamSession2, new i(nVar, str, System.currentTimeMillis()));
                obj = nVar.a();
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
