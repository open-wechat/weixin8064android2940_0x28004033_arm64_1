package ls0;

import com.tencent.maas.camstudio.MJCamoSession;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class ma extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vb f299834e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f299835f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f299836g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma(vb vbVar, String str, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f299834e = vbVar;
        this.f299835f = str;
        this.f299836g = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ma(this.f299834e, this.f299835f, this.f299836g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ma) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299833d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vb vbVar = this.f299834e;
            ReentrantReadWriteLock.ReadLock readLock = vbVar.f300093m;
            kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
            readLock.lock();
            try {
                boolean zN0 = vbVar.N0();
                String str = this.f299835f;
                if (zN0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasSafeCamoSession", str + " >> when call is release", null);
                    return Boolean.FALSE;
                }
                readLock.unlock();
                MJCamoSession mJCamoSession = vbVar.f300092i;
                if (mJCamoSession == null) {
                    return Boolean.FALSE;
                }
                this.f299833d = 1;
                th5.n nVar = new th5.n(uh5.f.b(this));
                this.f299836g.invoke(mJCamoSession, new i(nVar, str, System.currentTimeMillis()));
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
