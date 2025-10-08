package is0;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.r64;
import wq4.s64;

/* loaded from: classes10.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f272270d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f272271e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f272272f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f272273g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f272274h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f272275i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(List list, long j16, long j17, long j18, int i16, Continuation continuation) {
        super(2, continuation);
        this.f272271e = list;
        this.f272272f = j16;
        this.f272273g = j17;
        this.f272274h = j18;
        this.f272275i = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f272271e, this.f272272f, this.f272273g, this.f272274h, this.f272275i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272270d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                List list = this.f272271e;
                long j16 = this.f272272f;
                long j17 = this.f272273g;
                long j18 = this.f272274h;
                int i17 = this.f272275i;
                Result.Companion companion = Result.INSTANCE;
                r64 r64Var = new r64();
                r64Var.f408792e = 0.0f;
                r64Var.f408793f = 0.0f;
                r64Var.f408794g = d.a(d.f272285a, list);
                r64Var.f408797m = j16;
                r64Var.f408796i = j17;
                r64Var.f408795h = j18;
                r64Var.f408791d = i17;
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66577d = 341;
                lVar.f66576c = "/cgi-bin/micromsg-bin/getrecommendedmusiclist";
                lVar.f66574a = r64Var;
                lVar.f66575b = new s64();
                o oVarA = lVar.a();
                com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
                iVar.k(oVarA);
                this.f272270d = 1;
                obj = ch0.h.a(iVar, 0L, null, this, 3, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM311constructorimpl = Result.m311constructorimpl((s64) obj);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n("MicroMsg.CgiHelper", thM314exceptionOrNullimpl, "recommendMusic cgi error", new Object[0]);
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            return null;
        }
        return objM311constructorimpl;
    }
}
