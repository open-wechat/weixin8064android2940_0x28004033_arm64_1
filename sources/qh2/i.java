package qh2;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.NearbyLiveSquareReportStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import fk2.f3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;
import wq4.uu1;
import wq4.xi1;
import x52.c2;

/* loaded from: classes9.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xi1 f337044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uu1 f337045e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f337046f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(xi1 xi1Var, uu1 uu1Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f337044d = xi1Var;
        this.f337045e = uu1Var;
        this.f337046f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f337044d, this.f337045e, this.f337046f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        o oVar = o.f337059a;
        NearbyLiveSquareReportStruct nearbyLiveSquareReportStruct = new NearbyLiveSquareReportStruct();
        d dVar = d.f337028a;
        nearbyLiveSquareReportStruct.f56723m = vi.d.e(a3.f181960a).f381907d;
        nearbyLiveSquareReportStruct.f56724n = nearbyLiveSquareReportStruct.b("networkType", w4.c(a3.f181960a), true);
        b bVar = b.f337023e;
        nearbyLiveSquareReportStruct.f56726p = 5;
        JSONObject jSONObject = new JSONObject();
        xi1 xi1Var = this.f337044d;
        jSONObject.putOpt("loading_time", Integer.valueOf(xi1Var.getInteger(1)));
        jSONObject.putOpt("loading_time_from_click", Integer.valueOf(xi1Var.getInteger(5)));
        jSONObject.putOpt("enter_type", Integer.valueOf(xi1Var.getInteger(2)));
        jSONObject.putOpt("enter_reddot_type", Integer.valueOf(xi1Var.getInteger(4)));
        jSONObject.putOpt("status_flag", Long.valueOf(this.f337045e.getLong(2)));
        jSONObject.putOpt("isVerticalSquare", Integer.valueOf(this.f337046f ? 1 : 0));
        c2 c2Var = c2.f420104a;
        jSONObject.putOpt("isOpenSquareTabOp", ((o32.g) ((oh5.n) c2.f420128y).getValue()).p());
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        nearbyLiveSquareReportStruct.f56729s = nearbyLiveSquareReportStruct.b("opMsg", i0.r(string, ",", ";", false), true);
        ((f3) n0.c(f3.class)).Dg(nearbyLiveSquareReportStruct);
        nearbyLiveSquareReportStruct.k();
        return f0.f319900a;
    }
}
