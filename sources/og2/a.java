package og2;

import ah0.b0;
import ah0.v;
import bv4.n0;
import by1.g;
import com.tencent.mm.autogen.mmdata.rpt.EnterFinderLiveFromRedDotReportStruct;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import iw1.f0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f319477a = new a();

    public final void a(String contextId, int i16, String feedId, String liveId) throws JSONException {
        o.g(contextId, "contextId");
        o.g(feedId, "feedId");
        o.g(liveId, "liveId");
        ra raVarI0 = ((w6) n0.c(w6.class)).ke().I0("FinderLiveEntrance");
        EnterFinderLiveFromRedDotReportStruct enterFinderLiveFromRedDotReportStruct = new EnterFinderLiveFromRedDotReportStruct();
        enterFinderLiveFromRedDotReportStruct.f53330d = 1L;
        enterFinderLiveFromRedDotReportStruct.f53336j = enterFinderLiveFromRedDotReportStruct.b("ContextId", contextId, true);
        enterFinderLiveFromRedDotReportStruct.f53331e = i16;
        enterFinderLiveFromRedDotReportStruct.f53332f = enterFinderLiveFromRedDotReportStruct.b("FeedID", feedId, true);
        enterFinderLiveFromRedDotReportStruct.f53333g = enterFinderLiveFromRedDotReportStruct.b("LiveID", liveId, true);
        enterFinderLiveFromRedDotReportStruct.f53334h = enterFinderLiveFromRedDotReportStruct.b("RedDotTipsID", raVarI0 != null ? raVarI0.field_tipsId : null, true);
        if (raVarI0 != null) {
            JSONObject jSONObjectG = b0.g(raVarI0.c1());
            jSONObjectG.put("object_id", v.t(raVarI0.c1().getLong(0)));
            String string = jSONObjectG.toString();
            o.f(string, "toString(...)");
            enterFinderLiveFromRedDotReportStruct.f53337k = enterFinderLiveFromRedDotReportStruct.b("ReportExtInfo", i0.r(string, ",", ";", false), true);
        }
        String strYa = ((g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        enterFinderLiveFromRedDotReportStruct.f53335i = enterFinderLiveFromRedDotReportStruct.b("SessionID", strYa, true);
        m2.j("EnterFinderLiveFromRedDotReport", "report " + enterFinderLiveFromRedDotReportStruct.n(), null);
        enterFinderLiveFromRedDotReportStruct.k();
    }
}
