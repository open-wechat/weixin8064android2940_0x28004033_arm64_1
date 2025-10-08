package qh2;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.NearbyLiveSquareReportStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;
import x52.c2;
import x52.nl;

/* loaded from: classes9.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f337027d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar) {
        super(0);
        this.f337027d = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() throws JSONException {
        d dVar = d.f337028a;
        NearbyLiveSquareReportStruct nearbyLiveSquareReportStruct = new NearbyLiveSquareReportStruct();
        a aVar = this.f337027d;
        nearbyLiveSquareReportStruct.f56716f = (int) aVar.f337020s;
        nearbyLiveSquareReportStruct.f56714d = (int) aVar.f337017p;
        nearbyLiveSquareReportStruct.f56715e = (int) aVar.f337018q;
        nearbyLiveSquareReportStruct.f56717g = (int) aVar.f337019r;
        nearbyLiveSquareReportStruct.f56725o = aVar.f337012k;
        nearbyLiveSquareReportStruct.f56723m = vi.d.e(a3.f181960a).f381907d;
        nearbyLiveSquareReportStruct.f56721k = d.f337031d ? 1 : 0;
        nearbyLiveSquareReportStruct.f56724n = nearbyLiveSquareReportStruct.b("networkType", w4.c(a3.f181960a), true);
        b bVar = b.f337023e;
        nearbyLiveSquareReportStruct.f56726p = 8;
        nearbyLiveSquareReportStruct.f56718h = (int) aVar.f337021t;
        nearbyLiveSquareReportStruct.f56727q = aVar.f337015n;
        nearbyLiveSquareReportStruct.f56728r = nearbyLiveSquareReportStruct.b("tabName", aVar.f337016o, true);
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("isVerticalSquare", Integer.valueOf(d.f337037j ? 1 : 0));
        c2 c2Var = c2.f420104a;
        jSONObject.putOpt("isOpenSquareTabOp", ((o32.g) ((oh5.n) c2.f420128y).getValue()).p());
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        nearbyLiveSquareReportStruct.f56729s = nearbyLiveSquareReportStruct.b("opMsg", i0.r(string, ",", ";", false), true);
        Integer numValueOf = Integer.valueOf((int) (aVar.f337010i - d.f337036i));
        if ((numValueOf.intValue() > 0) == false) {
            numValueOf = null;
        }
        nearbyLiveSquareReportStruct.f56730t = numValueOf != null ? numValueOf.intValue() : 1;
        Integer numValueOf2 = Integer.valueOf((int) (aVar.f337010i - aVar.f337002a));
        if ((numValueOf2.intValue() > 0) == false) {
            numValueOf2 = null;
        }
        nearbyLiveSquareReportStruct.f56731u = numValueOf2 != null ? numValueOf2.intValue() : 1;
        Integer numValueOf3 = Integer.valueOf((int) (aVar.f337010i - aVar.f337002a));
        if ((numValueOf3.intValue() > 0) == false) {
            numValueOf3 = null;
        }
        nearbyLiveSquareReportStruct.f56732v = numValueOf3 != null ? numValueOf3.intValue() : 1;
        nearbyLiveSquareReportStruct.f56733w = aVar.f337014m;
        JSONObject jSONObject2 = new JSONObject();
        nl nlVar = nl.f420402a;
        jSONObject2.put("isOpenSquareTouchPreload", ((Number) ((o32.g) ((oh5.n) nl.L0).getValue()).p()).intValue());
        String string2 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        nearbyLiveSquareReportStruct.f56734x = nearbyLiveSquareReportStruct.b("exptJson", i0.r(string2, ",", ";", false), true);
        nearbyLiveSquareReportStruct.f56735y = aVar.f337013l;
        nearbyLiveSquareReportStruct.f56736z = aVar.f337006e;
        if (d.f337032e) {
            nearbyLiveSquareReportStruct.f56721k = 2;
        }
        StringBuilder sb6 = new StringBuilder("report24459: ");
        String strN = nearbyLiveSquareReportStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        sb6.append(i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
        sb6.append(" \uff0cisFromRedClick = ");
        sb6.append(d.f337032e);
        m2.j("FinderLiveNewSquareReporter", sb6.toString(), null);
        nearbyLiveSquareReportStruct.k();
        return f0.f319900a;
    }
}
