package is0;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.fg;
import wq4.gg;

/* loaded from: classes6.dex */
public final class b extends l implements p {

    /* renamed from: d */
    public int f272276d;

    /* renamed from: e */
    public final /* synthetic */ long f272277e;

    /* renamed from: f */
    public final /* synthetic */ String f272278f;

    /* renamed from: g */
    public final /* synthetic */ int f272279g;

    /* renamed from: h */
    public final /* synthetic */ int f272280h;

    /* renamed from: i */
    public final /* synthetic */ long f272281i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j16, String str, int i16, int i17, long j17, Continuation continuation) {
        super(2, continuation);
        this.f272277e = j16;
        this.f272278f = str;
        this.f272279g = i16;
        this.f272280h = i17;
        this.f272281i = j17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f272277e, this.f272278f, this.f272279g, this.f272280h, this.f272281i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272276d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                long j16 = this.f272277e;
                String str = this.f272278f;
                int i17 = this.f272279g;
                int i18 = this.f272280h;
                long j17 = this.f272281i;
                Result.Companion companion = Result.INSTANCE;
                fg fgVar = new fg();
                fgVar.f399032e = j16;
                fgVar.f399033f = str;
                fgVar.f399034g = i17;
                fgVar.f399035h = i18;
                fgVar.f399036i = j17;
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66577d = 3645;
                lVar.f66576c = "/cgi-bin/micromsg-bin/sprbgmsearch";
                lVar.f66574a = fgVar;
                lVar.f66575b = new gg();
                o oVarA = lVar.a();
                com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
                iVar.k(oVarA);
                this.f272276d = 1;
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
            objM311constructorimpl = Result.m311constructorimpl((gg) obj);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n("MicroMsg.CgiHelper", thM314exceptionOrNullimpl, "searchMMMusic cgi error", new Object[0]);
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            return null;
        }
        return objM311constructorimpl;
    }
}
