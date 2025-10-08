package m94;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RecommendActionFlowStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.topstory.ui.home.l0;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.repairer.config.search.RepairerConfigTopStoryPreRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import h94.b0;
import h94.v;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.Metadata;
import o94.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import v55.c1;
import vt.i0;
import wa0.h0;
import wq4.ox6;
import wq4.pu2;
import wq4.qu2;
import wq4.t20;
import wq4.x96;
import wt.e0;
import xa0.c0;
import xa0.g0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lm94/c;", "Lcom/tencent/mm/plugin/lite/api/p;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-topstory_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class c extends com.tencent.mm.plugin.lite.api.p implements u0 {

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f303649g = new HashMap();

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        LinkedList linkedList;
        m2.j("MicroMsg.LiteAppJsApiGetK1KData", jSONObject != null ? jSONObject.toString() : null, null);
        if (jSONObject != null) {
            try {
                x96 x96Var = new x96();
                ((h0) ((g0) n0.c(g0.class))).getClass();
                x96Var.f414138p = u.i();
                x96Var.f414133h = jSONObject.optString("query", "");
                x96Var.f414132g = jSONObject.optInt("offset", 0);
                x96Var.f414134i = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 21);
                x96Var.f414130e = jSONObject.optString("sessionId", "");
                x96Var.f414131f = jSONObject.optString("subSessionId", "");
                x96Var.f414129d = jSONObject.optString("searchId", "");
                x96Var.f414136n = jSONObject.optString("requestId", "");
                x96Var.f414141s = jSONObject.optInt("tagId", 0);
                x96Var.f414142t = jSONObject.optString("navigationId", "");
                x96Var.f414145w = o1.b();
                x96Var.D = jSONObject.optBoolean("directRequest", false);
                x96Var.B = jSONObject.optString("homeMsgId", "");
                x96Var.C = jSONObject.optString("redPointMsgId", "");
                String strOptString = jSONObject.optString("extReqParams", "");
                if (!x8.K0(strOptString)) {
                    JSONArray jSONArray = new JSONArray(strOptString);
                    int length = jSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i16);
                        t20 t20Var = new t20();
                        t20Var.f410410d = jSONObject2.optString("key", "");
                        t20Var.f410411e = jSONObject2.optLong("uintValue", 0L);
                        t20Var.f410412f = jSONObject2.optString("textValue", "");
                        x96Var.f414137o.add(t20Var);
                    }
                }
                if (((i0) ((e0) n0.c(e0.class))).da().k0().size() > 0) {
                    x96Var.A = new pu2();
                    for (BallInfo ballInfo : ((i0) ((e0) n0.c(e0.class))).da().k0()) {
                        int i17 = ballInfo.f87634d;
                        if (i17 == 2 || i17 == 50) {
                            String strG = ballInfo.g("rawUrl", "");
                            kotlin.jvm.internal.o.f(strG, "getStringExtra(...)");
                            if (!x8.K0(strG)) {
                                if (!wk5.i0.w(strG, "https://" + w9.a(R.string.fy9) + "/s", false)) {
                                    if (wk5.i0.w(strG, "http://" + w9.a(R.string.fy9) + "/s", false)) {
                                    }
                                }
                                qu2 qu2Var = new qu2();
                                qu2Var.f408499d = strG;
                                pu2 pu2Var = x96Var.A;
                                if (pu2Var != null && (linkedList = pu2Var.f407646d) != null) {
                                    linkedList.add(qu2Var);
                                }
                                m2.j("MicroMsg.LiteAppJsApiGetK1KData", "add float ball url %s", strG);
                            }
                        }
                    }
                }
                m2.j("MicroMsg.LiteAppJsApiGetK1KData", "channelId = %s directRequest = %s preRequestMode = %s", Integer.valueOf(x96Var.f414141s), Boolean.valueOf(x96Var.D), Integer.valueOf(c1.f378898a.g(new RepairerConfigTopStoryPreRequest())));
                int iOptInt = jSONObject.optInt("preTabChannelId", 0);
                z(5, x96Var, 0);
                y(x96Var, true, iOptInt);
            } catch (Exception e16) {
                m2.n("MicroMsg.LiteAppJsApiGetK1KData", e16, "getSearchData", new Object[0]);
                this.f134947f.a("Error");
            }
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        HashMap map = this.f303649g;
        if (map.values() != null) {
            Collection collectionValues = map.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            if (ph5.n0.M(collectionValues, n1Var) && (n1Var instanceof k94.b)) {
                k94.b bVar = (k94.b) n1Var;
                map.remove(Integer.valueOf(bVar.f287843f.f414141s));
                if (map.isEmpty()) {
                    j1.d().s(1943, this);
                    m2.j("MicroMsg.LiteAppJsApiGetK1KData", "cacheCgi.isEmpty() = " + map.isEmpty(), null);
                }
                x96 x96Var = bVar.f287843f;
                kotlin.jvm.internal.o.f(x96Var, "getHomeContext(...)");
                z(6, x96Var, i17);
                if (i16 != 0 || i17 != 0) {
                    m2.j("MicroMsg.LiteAppJsApiGetK1KData", "netscene topstory error", null);
                    this.f134947f.a(str);
                    return;
                }
                String str2 = ((ox6) bVar.f287842e.f66621b.f66604a).f406877f;
                if (x96Var != null && b0.l(x96Var.f414141s)) {
                    ((g94.m) ((v) n0.c(v.class))).aa().J(r7.f406880i);
                    m2.j("MicroMsg.LiteAppJsApiGetK1KData", "try to clear haokan red dot", null);
                }
                if (x96Var != null && b0.m(x96Var.f414141s)) {
                    m2.j("MicroMsg.LiteAppJsApiGetK1KData", "clear home red dot", null);
                    ((g94.m) ((v) n0.c(v.class))).aa().l();
                    g94.p pVarAa = ((g94.m) ((v) n0.c(v.class))).aa();
                    c0 c0Var = pVarAa.f236892e;
                    if (c0Var != null) {
                        ((l0) c0Var).d(pVarAa.x());
                    }
                }
                if (x96Var != null && b0.n(x96Var.f414141s)) {
                    m2.j("MicroMsg.LiteAppJsApiGetK1KData", "clear home red dot", null);
                    ((g94.m) ((v) n0.c(v.class))).aa().m();
                    g94.p pVarAa2 = ((g94.m) ((v) n0.c(v.class))).aa();
                    c0 c0Var2 = pVarAa2.f236892e;
                    if (c0Var2 != null) {
                        ((l0) c0Var2).e(pVarAa2.x());
                    }
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("json", str2);
                jSONObject.put("isCache", false);
                m2.j("MicroMsg.LiteAppJsApiGetK1KData", "search data: " + str2, null);
                this.f134947f.d(jSONObject, false);
            }
        }
    }

    public final void y(x96 x96Var, boolean z16, int i16) {
        int i17 = x96Var.f414141s;
        m2.j("MicroMsg.LiteAppJsApiGetK1KData", "loadDataFromServer, preTabChannelId = %s\uff0chomeContext channelId = %s, hashcode = %s, needCallback = %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(hashCode()), Boolean.valueOf(z16));
        k94.b bVar = new k94.b(x96Var, i16);
        j1.d().a(1943, this);
        j1.d().g(bVar);
        this.f303649g.put(Integer.valueOf(i17), bVar);
        m2.j("MicroMsg.LiteAppJsApiGetK1KData", "Start new net scene", null);
    }

    public final void z(int i16, x96 x96Var, int i17) {
        RecommendActionFlowStruct recommendActionFlowStruct = new RecommendActionFlowStruct();
        recommendActionFlowStruct.f56959d = i16;
        recommendActionFlowStruct.f56960e = System.currentTimeMillis();
        recommendActionFlowStruct.f56961f = recommendActionFlowStruct.b("sessionId", x96Var.f414130e, true);
        recommendActionFlowStruct.f56962g = x96Var.f414141s;
        recommendActionFlowStruct.f56963h = recommendActionFlowStruct.b("searchId", x96Var.f414129d, true);
        recommendActionFlowStruct.f56965j = recommendActionFlowStruct.b("requestId", x96Var.f414136n, true);
        recommendActionFlowStruct.f56964i = x96Var.f414132g;
        recommendActionFlowStruct.f56966k = recommendActionFlowStruct.b(DownloadInfo.NETTYPE, o1.b(), true);
        recommendActionFlowStruct.f56969n = i17;
        recommendActionFlowStruct.k();
    }
}
