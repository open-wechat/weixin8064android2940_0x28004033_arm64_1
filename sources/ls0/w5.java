package ls0;

import com.tencent.maas.instamovie.MJExportSettings;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class w5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f300124d;

    /* renamed from: e, reason: collision with root package name */
    public Object f300125e;

    /* renamed from: f, reason: collision with root package name */
    public int f300126f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f300127g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l7 f300128h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b0 f300129i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MJExportSettings f300130m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(l7 l7Var, b0 b0Var, MJExportSettings mJExportSettings, Continuation continuation) {
        super(2, continuation);
        this.f300128h = l7Var;
        this.f300129i = b0Var;
        this.f300130m = mJExportSettings;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w5 w5Var = new w5(this.f300128h, this.f300129i, this.f300130m, continuation);
        w5Var.f300127g = obj;
        return w5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w5) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        kotlinx.coroutines.flow.k kVar;
        kotlin.jvm.internal.c0 c0Var;
        kotlin.jvm.internal.e0 e0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300126f;
        b0 b0Var = this.f300129i;
        l7 l7Var = this.f300128h;
        MJExportSettings mJExportSettings = this.f300130m;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kVar = (kotlinx.coroutines.flow.k) this.f300127g;
            c0Var = new kotlin.jvm.internal.c0();
            e0Var = new kotlin.jvm.internal.e0();
            kotlinx.coroutines.flow.m0 m0Var = new kotlinx.coroutines.flow.m0(l7.b(l7Var, b0Var, mJExportSettings, false), new t5(mJExportSettings, c0Var, null));
            u5 u5Var = new u5(e0Var, kVar);
            this.f300127g = kVar;
            this.f300124d = c0Var;
            this.f300125e = e0Var;
            this.f300126f = 1;
            if (m0Var.a(u5Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            e0Var = (kotlin.jvm.internal.e0) this.f300125e;
            c0Var = (kotlin.jvm.internal.c0) this.f300124d;
            kVar = (kotlinx.coroutines.flow.k) this.f300127g;
            ResultKt.throwOnFailure(obj);
        }
        if (c0Var.f292771d) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasMovieSessionManager", "retry export", null);
            kotlinx.coroutines.flow.j jVarB = l7.b(l7Var, b0Var, mJExportSettings, true);
            v5 v5Var = new v5(e0Var, kVar);
            this.f300127g = null;
            this.f300124d = null;
            this.f300125e = null;
            this.f300126f = 2;
            if (((al5.g) jVarB).a(v5Var, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
