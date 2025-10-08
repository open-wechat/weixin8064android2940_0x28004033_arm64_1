package at0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import ls0.l7;
import oh5.f0;

/* loaded from: classes6.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f9064d;

    /* renamed from: e */
    public /* synthetic */ Object f9065e;

    /* renamed from: f */
    public final /* synthetic */ m f9066f;

    /* renamed from: g */
    public final /* synthetic */ long f9067g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f9068h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, long j16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f9066f = mVar;
        this.f9067g = j16;
        this.f9068h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k kVar = new k(this.f9066f, this.f9067g, this.f9068h, continuation);
        kVar.f9065e = obj;
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f9064d;
        f0 f0Var = f0.f319900a;
        di5.l lVar = this.f9068h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l7 l7Var = this.f9066f.f9076g;
            if (l7Var == null) {
                m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "startPlay: movieSessionManager is null", null);
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
                return f0Var;
            }
            MJTime mJTimeFromMilliseconds = MJTime.fromMilliseconds(this.f9067g);
            kotlin.jvm.internal.o.f(mJTimeFromMilliseconds, "fromMilliseconds(...)");
            this.f9064d = 1;
            obj = l7.p(l7Var, mJTimeFromMilliseconds, null, this, 2, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "startPlay: ret " + zBooleanValue, null);
        Result.Companion companion2 = Result.INSTANCE;
        lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.valueOf(zBooleanValue))));
        return f0Var;
    }
}
