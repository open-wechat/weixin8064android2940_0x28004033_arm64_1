package ls0;

import com.tencent.maas.camstudio.MJCamSession;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q9 f299724e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f299725f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f299726g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(q9 q9Var, String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f299724e = q9Var;
        this.f299725f = str;
        this.f299726g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j8(this.f299724e, this.f299725f, this.f299726g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299723d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q9 q9Var = this.f299724e;
            ReentrantReadWriteLock.ReadLock readLock = q9Var.f299955n;
            kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
            readLock.lock();
            try {
                MJCamSession mJCamSession = q9Var.f299954m;
                boolean zA = q9.a(q9Var);
                String str = this.f299725f;
                if (zA || mJCamSession == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasSafeCamSession", str + " >> when call is release", null);
                    return null;
                }
                readLock.unlock();
                this.f299723d = 1;
                obj = j.a(str, this.f299726g, this);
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
