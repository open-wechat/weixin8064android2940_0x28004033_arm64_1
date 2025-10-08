package ls0;

import com.tencent.maas.camstudio.MJCamSession;
import com.tencent.maas.camstudio.MJCamTemplateOverridingParams;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f300049d;

    /* renamed from: e, reason: collision with root package name */
    public Object f300050e;

    /* renamed from: f, reason: collision with root package name */
    public Object f300051f;

    /* renamed from: g, reason: collision with root package name */
    public int f300052g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f300053h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q9 f300054i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MJCamTemplateOverridingParams f300055m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(String str, q9 q9Var, MJCamTemplateOverridingParams mJCamTemplateOverridingParams, Continuation continuation) {
        super(2, continuation);
        this.f300053h = str;
        this.f300054i = q9Var;
        this.f300055m = mJCamTemplateOverridingParams;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u7(this.f300053h, this.f300054i, this.f300055m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300052g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("beginUseTemplateV2 >> ");
            String str = this.f300053h;
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", sb6.toString(), null);
            q9 q9Var = this.f300054i;
            ReentrantReadWriteLock.ReadLock readLock = q9Var.f299955n;
            kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
            readLock.lock();
            try {
                if (q9.a(q9Var)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasSafeCamSession", "beginUseTemplateV2 >> when call is release", null);
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new Exception("when call is release"))));
                }
                readLock.unlock();
                long jCurrentTimeMillis = System.currentTimeMillis();
                MJCamTemplateOverridingParams mJCamTemplateOverridingParams = this.f300055m;
                this.f300049d = mJCamTemplateOverridingParams;
                this.f300050e = q9Var;
                this.f300051f = str;
                this.f300052g = 1;
                th5.n nVar = new th5.n(uh5.f.b(this));
                t7 t7Var = new t7(nVar, jCurrentTimeMillis);
                if (mJCamTemplateOverridingParams == null) {
                    MJCamSession mJCamSession = q9Var.f299954m;
                    if (mJCamSession != null) {
                        mJCamSession.f(str, t7Var);
                    }
                } else {
                    MJCamSession mJCamSession2 = q9Var.f299954m;
                    if (mJCamSession2 != null) {
                        mJCamSession2.g(str, mJCamTemplateOverridingParams, t7Var);
                    }
                }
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
