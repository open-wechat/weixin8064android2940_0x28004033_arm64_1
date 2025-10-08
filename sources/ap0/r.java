package ap0;

import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f8465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f8466e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f8467f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f8468g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Segment f8469h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f8470i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(j jVar, String str, a0 a0Var, Segment segment, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f8466e = jVar;
        this.f8467f = str;
        this.f8468g = a0Var;
        this.f8469h = segment;
        this.f8470i = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f8466e, this.f8467f, this.f8468g, this.f8469h, this.f8470i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        qo0.d dVarC;
        op0.c cVarE4;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f8465d;
        j jVar = this.f8466e;
        a0 a0Var = this.f8468g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int iOrdinal = jVar.ordinal();
            if (iOrdinal == 0) {
                dVarC = qo0.e.c(com.tencent.maas.material.g.TimbreVoiceChange);
            } else {
                if (iOrdinal != 1) {
                    throw new oh5.j();
                }
                dVarC = qo0.e.c(com.tencent.maas.material.g.TimbreTTS);
            }
            StringBuilder sb6 = new StringBuilder("loadTTSTimbreList: roleId ");
            String str = this.f8467f;
            sb6.append(str);
            sb6.append(" scene ");
            sb6.append(dVarC);
            m2.j("TimbrePanelUIC", sb6.toString(), null);
            rp0.e eVar = a0Var.f8436z;
            this.f8465d = 1;
            if (eVar.c(str, this.f8469h, dVarC, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (this.f8470i && (cVarE4 = a0Var.e4()) != null) {
            a0Var.B.a(null, cVarE4, jVar);
        }
        return f0.f319900a;
    }
}
