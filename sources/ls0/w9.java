package ls0;

import com.tencent.maas.camstudio.MJCamTemplateOverridingParams;
import com.tencent.maas.camstudio.MJCamoSession;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f300134d;

    /* renamed from: e, reason: collision with root package name */
    public Object f300135e;

    /* renamed from: f, reason: collision with root package name */
    public Object f300136f;

    /* renamed from: g, reason: collision with root package name */
    public int f300137g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f300138h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ vb f300139i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MJCamTemplateOverridingParams f300140m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(String str, vb vbVar, MJCamTemplateOverridingParams mJCamTemplateOverridingParams, Continuation continuation) {
        super(2, continuation);
        this.f300138h = str;
        this.f300139i = vbVar;
        this.f300140m = mJCamTemplateOverridingParams;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w9(this.f300138h, this.f300139i, this.f300140m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300137g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("beginUseTemplateV2 >> ");
            String str = this.f300138h;
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", sb6.toString(), null);
            vb vbVar = this.f300139i;
            ReentrantReadWriteLock.ReadLock readLock = vbVar.f300093m;
            kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
            readLock.lock();
            try {
                if (vbVar.N0()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasSafeCamoSession", "beginUseTemplateV2 >> when call is release", null);
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new Exception("when call is release"))));
                }
                readLock.unlock();
                long jCurrentTimeMillis = System.currentTimeMillis();
                MJCamTemplateOverridingParams mJCamTemplateOverridingParams = this.f300140m;
                this.f300134d = mJCamTemplateOverridingParams;
                this.f300135e = vbVar;
                this.f300136f = str;
                this.f300137g = 1;
                th5.n nVar = new th5.n(uh5.f.b(this));
                v9 v9Var = new v9(nVar, jCurrentTimeMillis);
                if (mJCamTemplateOverridingParams == null) {
                    MJCamoSession mJCamoSession = vbVar.f300092i;
                    if (mJCamoSession != null) {
                        mJCamoSession.f(str, v9Var);
                    }
                } else {
                    MJCamoSession mJCamoSession2 = vbVar.f300092i;
                    if (mJCamoSession2 != null) {
                        mJCamoSession2.g(str, mJCamTemplateOverridingParams, v9Var);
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
