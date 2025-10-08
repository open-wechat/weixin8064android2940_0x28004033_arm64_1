package qh2;

import com.tencent.mm.autogen.mmdata.rpt.NearbyLiveSquareReportStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes9.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f337056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f337057e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f337058f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(b bVar, int i16, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f337056d = bVar;
        this.f337057e = i16;
        this.f337058f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f337056d, this.f337057e, this.f337058f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        n nVar = (n) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        NearbyLiveSquareReportStruct nearbyLiveSquareReportStruct = new NearbyLiveSquareReportStruct();
        d dVar = d.f337028a;
        nearbyLiveSquareReportStruct.f56723m = vi.d.e(a3.f181960a).f381907d;
        nearbyLiveSquareReportStruct.f56724n = nearbyLiveSquareReportStruct.b("networkType", w4.c(a3.f181960a), true);
        nearbyLiveSquareReportStruct.f56726p = this.f337056d.f337026d;
        nearbyLiveSquareReportStruct.f56725o = this.f337057e;
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("reddot_type", new Integer(this.f337058f ? 2 : 1));
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        nearbyLiveSquareReportStruct.f56729s = nearbyLiveSquareReportStruct.b("opMsg", i0.r(string, ",", ";", false), true);
        m2.j("FinderLiveNewSquareStateReporter", "reportSquareRedILog\uff1a\n " + nearbyLiveSquareReportStruct.n(), null);
        nearbyLiveSquareReportStruct.k();
        return f0.f319900a;
    }
}
