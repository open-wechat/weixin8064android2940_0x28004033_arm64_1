package ki4;

import android.content.res.Resources;
import bv4.n0;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import mh4.o0;
import mh4.z0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.b1;
import ph5.c1;
import ph5.p0;
import sb0.g2;

/* loaded from: classes9.dex */
public final class q implements fi4.c {

    /* renamed from: a */
    public final y f290442a;

    /* renamed from: b */
    public final MMActivity f290443b;

    /* renamed from: c */
    public List f290444c;

    /* renamed from: d */
    public String f290445d;

    /* renamed from: e */
    public String f290446e;

    /* renamed from: f */
    public boolean f290447f;

    /* renamed from: g */
    public String f290448g;

    /* renamed from: h */
    public String f290449h;

    /* renamed from: i */
    public long f290450i;

    /* renamed from: j */
    public long f290451j;

    /* renamed from: k */
    public long f290452k;

    /* renamed from: l */
    public int f290453l;

    /* renamed from: m */
    public boolean f290454m;

    /* renamed from: n */
    public boolean f290455n;

    /* renamed from: o */
    public boolean f290456o;

    /* renamed from: p */
    public final String f290457p;

    /* renamed from: q */
    public boolean f290458q;

    /* renamed from: r */
    public int f290459r;

    public q(y session, MMActivity context) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(context, "context");
        this.f290442a = session;
        this.f290443b = context;
        this.f290444c = p0.f327427d;
        this.f290445d = "";
        this.f290446e = "";
        this.f290448g = "";
        this.f290449h = "";
        String string = context.getResources().getString(R.string.nv6);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f290457p = string;
        this.f290458q = session.a().f290468a.optLong("hideHotSearch", 0L) == 0;
        this.f290459r = 3;
    }

    @Override // fi4.c
    public void a() {
    }

    public final void b() throws JSONException {
        y yVar = this.f290442a;
        c cVar = c.f290355a;
        JSONObject jSONObjectA = cVar.a();
        if (jSONObjectA != null) {
            try {
                if (kotlin.jvm.internal.o.b(jSONObjectA.optString("lastSessionId", ""), yVar.f229609a)) {
                    this.f290455n = true;
                    m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] extendCacheTime: same sessionId, set ignoreExpose=true", null);
                } else {
                    this.f290455n = false;
                }
                JSONObject jSONObject = new JSONObject(jSONObjectA.toString());
                jSONObject.put("lastSessionId", yVar.f229609a);
                jSONObject.put("lastUpdateTime", System.currentTimeMillis());
                cVar.c(jSONObject);
                m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] extendCacheTime: updated lastUpdateTime to extend cache validity", null);
            } catch (Exception e16) {
                m2.e("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] extendCacheTime error", e16);
            }
        }
    }

    @Override // fi4.c
    public void c(int i16) {
        this.f290459r = i16;
    }

    public final String d(boolean z16, String str, boolean z17) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_from_change", Integer.valueOf(this.f290453l));
        if (z16) {
            if (str == null) {
                str = this.f290446e + System.currentTimeMillis();
            }
            linkedHashMap.put("clickId", str);
        }
        if (z17) {
            int i16 = this.f290453l;
            if (i16 == 0) {
                try {
                    ((bi4.e) ((o0) n0.c(o0.class))).getClass();
                    long j16 = bi4.e.f16386d.f305335a;
                    if (j16 > 0) {
                        linkedHashMap.put("clksearch_tsms", Long.valueOf(j16));
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.FTSGlobalTeachHotSearchData", "Failed to get search entry statistics", e16);
                }
            } else if (i16 == 1) {
                long j17 = this.f290450i;
                if (j17 > 0) {
                    linkedHashMap.put("clkchange_tsms", Long.valueOf(j17));
                }
            }
            long j18 = this.f290451j;
            if (j18 > 0) {
                linkedHashMap.put("clientreq_tsms", Long.valueOf(j18));
            }
            long j19 = this.f290452k;
            if (j19 > 0) {
                linkedHashMap.put("clientreturn_tsms", Long.valueOf(j19));
            }
        }
        String string = new JSONObject(linkedHashMap).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void e() throws JSONException {
        c cVar = c.f290355a;
        JSONObject jSONObjectA = cVar.a();
        if (jSONObjectA == null) {
            m2.s("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] refreshCacheKey: no existing config found", null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jSONObjectA.toString());
            String str = this.f290442a.f229609a;
            jSONObject.put("cache_key", str);
            jSONObject.put("lastUpdateTime", System.currentTimeMillis());
            cVar.c(jSONObject);
            m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] refreshCacheKey: updated cache_key from " + jSONObjectA.optString("cache_key", "") + " to " + str, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] refreshCacheKey error", e16);
        }
    }

    public final void f(ph4.a aVar, ph4.b bVar, String str) {
        String str2 = this.f290442a.f229609a;
        String str3 = this.f290446e;
        String str4 = this.f290445d;
        int i16 = this.f290459r;
        String title = this.f290457p;
        kotlin.jvm.internal.o.g(title, "title");
        ph4.c cVar = new ph4.c(aVar, bVar, str2, str3, str4, 0, "", str, i16 + "|2|" + r0.b(title, ProtocolPackage.ServerEncoding), "100000410", this.f290454m);
        cVar.f327389n = d(false, null, aVar == ph4.a.f327338e);
        ((t0) ((mh4.t0) n0.c(mh4.t0.class))).Fa().k(cVar.a());
    }

    public final void g(hi4.f actionId, boolean z16) {
        String str;
        kotlin.jvm.internal.o.g(actionId, "actionId");
        if (actionId == hi4.f.f262025f ? !z16 : z16) {
            hi4.g[] gVarArr = hi4.g.f262029d;
            str = "1205";
        } else {
            hi4.g[] gVarArr2 = hi4.g.f262029d;
            str = "1206";
        }
        y yVar = this.f290442a;
        hi4.e eVar = new hi4.e(yVar.f229609a, null, null, 0, 3, actionId, 0L, str, null, null, 0, null, 0, 8014, null);
        int iOrdinal = actionId.ordinal();
        gi4.k kVar = yVar.f229610b;
        if (iOrdinal == 0) {
            kVar.d("hot-search-switch-status-" + yVar.f229609a, eVar);
        } else if (iOrdinal == 1) {
            kVar.c(eVar);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            kVar.getClass();
            eVar.toString();
            kVar.b(eVar);
        }
    }

    public final void h(int i16, y session, di5.a aVar) {
        y yVar;
        r rVar;
        y yVar2;
        String str;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f290445d = string;
        p pVar = new p(this, i16, aVar);
        kotlin.jvm.internal.o.g(session, "session");
        s.f290461b = new WeakReference(pVar);
        s.f290462c = i16;
        s.f290464e = new WeakReference(session);
        m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] requestForRealDataWithAction: starting network request with actionType=" + i16, null);
        String str2 = "";
        s.f290463d = string;
        ArrayList arrayList = new ArrayList();
        int i17 = 2;
        try {
            String strT = ((g2) ((z0) n0.c(z0.class))).aa().t("websearch:history0", "");
            m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachDataMgr", "getHistoryList: " + strT, null);
            kotlin.jvm.internal.o.d(strT);
            JSONArray jSONArrayE = ii4.a.e(strT);
            if (jSONArrayE != null) {
                int length = jSONArrayE.length();
                int i18 = 0;
                while (i18 < length) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayE.optJSONObject(i18);
                    if (jSONObjectOptJSONObject != null) {
                        oh5.l[] lVarArr = new oh5.l[i17];
                        lVarArr[0] = new oh5.l("hotword", jSONObjectOptJSONObject.optString("hotword", ""));
                        lVarArr[1] = new oh5.l(AppMeasurement.Param.TIMESTAMP, Long.valueOf(jSONObjectOptJSONObject.optLong(AppMeasurement.Param.TIMESTAMP, 0L)));
                        arrayList.add(c1.j(lVarArr));
                    }
                    i18++;
                    i17 = 2;
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] getHotSearchHistoryData error", e16);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("hisSwitch", 1);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            oh5.l[] lVarArr2 = new oh5.l[2];
            Object obj = map.get("hotword");
            String str3 = obj instanceof String ? (String) obj : null;
            if (str3 == null) {
                str3 = "";
            }
            lVarArr2[0] = new oh5.l("query", str3);
            Object obj2 = map.get(AppMeasurement.Param.TIMESTAMP);
            Long l16 = obj2 instanceof Long ? (Long) obj2 : null;
            lVarArr2[1] = new oh5.l(AppMeasurement.Param.TIMESTAMP, Long.valueOf(l16 != null ? l16.longValue() : 0L));
            arrayList2.add(c1.j(lVarArr2));
        }
        linkedHashMap.put("hisList", arrayList2);
        p0 p0Var = p0.f327427d;
        linkedHashMap.put("recentSearchList", p0Var);
        linkedHashMap.put("operate_list", ph5.b0.c(c1.j(new oh5.l("type", 2), new oh5.l(AppMeasurement.Param.TIMESTAMP, Integer.valueOf((int) (System.currentTimeMillis() / 1000))))));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("guessReqInfo", c1.j(new oh5.l("requestId", string), new oh5.l("onlyConfig", Boolean.FALSE), new oh5.l("is_change_btn", Integer.valueOf(s.f290462c)), new oh5.l("hotwordList", p0Var), new oh5.l("clickList", p0Var)));
        linkedHashMap2.put("finderReqInfo", b1.d(new oh5.l("exposeList", p0Var)));
        linkedHashMap2.put("hisReqInfo", linkedHashMap);
        linkedHashMap2.put("action_type", Integer.valueOf(s.f290462c));
        linkedHashMap2.put("params", p0Var);
        c cVar = c.f290355a;
        JSONObject jSONObjectA = cVar.a();
        String strOptString = jSONObjectA != null ? jSONObjectA.optString("ctx", "") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        linkedHashMap2.put("ctx", strOptString);
        JSONObject jSONObjectA2 = cVar.a();
        String strOptString2 = jSONObjectA2 != null ? jSONObjectA2.optString("cache_key", "") : null;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        if (strOptString2.length() > 0) {
            linkedHashMap2.put("cache_key", strOptString2);
            m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] using cached cache_key: ".concat(strOptString2), null);
        } else if (s.f290462c == 0) {
            WeakReference weakReference = s.f290464e;
            if (weakReference != null && (yVar = (y) weakReference.get()) != null) {
                String str4 = yVar.f229609a;
                linkedHashMap2.put("cache_key", str4);
                m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] no cached cache_key, using session.sessionId as cache_key: " + str4, null);
            }
        } else {
            m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] no cached cache_key and actionType=" + s.f290462c + ", not setting cache_key", null);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 103);
        linkedHashMap3.put("requestId", string);
        linkedHashMap3.put("h5Version", 100000410);
        WeakReference weakReference2 = s.f290464e;
        if (weakReference2 != null && (yVar2 = (y) weakReference2.get()) != null && (str = yVar2.f229609a) != null) {
            str2 = str;
        }
        linkedHashMap3.put("sessionId", str2);
        linkedHashMap3.put("requestType", 0);
        linkedHashMap3.put("ignoreCache", Boolean.TRUE);
        try {
            String string2 = new JSONObject(c1.q(linkedHashMap2)).toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            linkedHashMap3.put("guideInfo", string2);
            m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] hotSearch guideinfo param: " + string2, null);
        } catch (Exception e17) {
            m2.e("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] hotSearch json convert fail", e17);
            linkedHashMap3.put("guideInfo", "{}");
        }
        m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] tryGetCgi: finalParams=" + linkedHashMap3, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        WeakReference weakReference3 = s.f290461b;
        if (weakReference3 != null && (rVar = (r) weakReference3.get()) != null) {
            ((p) rVar).f290439a.f290451j = jCurrentTimeMillis;
            m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] Request started at " + jCurrentTimeMillis, null);
        }
        ((t0) n0.c(t0.class)).Fa().f(linkedHashMap3);
        m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] tryGetCgi: network request initiated at " + jCurrentTimeMillis, null);
    }

    public final void i(t scene, int i16, di5.a onDataReady) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(onDataReady, "onDataReady");
        m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] refreshData by " + scene + ", actionType:" + i16, null);
        if (this.f290456o) {
            m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] refreshData by " + scene + ", isRequesting skip", null);
            return;
        }
        this.f290456o = true;
        try {
            int iOrdinal = scene.ordinal();
            y yVar = this.f290442a;
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    return;
                }
                m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] REFRESH_BUTTON: requesting new data", null);
                h(i16, yVar, onDataReady);
                return;
            }
            this.f290453l = 0;
            List<k0> listE = s.f290460a.e(i16);
            if (listE == null) {
                m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] INIT_DATA: no cache, requesting CGI", null);
                e();
                h(i16, yVar, onDataReady);
                return;
            }
            this.f290444c = listE;
            g(hi4.f.f262026g, this.f290458q);
            for (k0 k0Var : listE) {
                k0Var.f290428d = this;
                k0Var.f290427c = yVar;
            }
            j();
            this.f290454m = true;
            b();
            this.f290456o = false;
            onDataReady.invoke();
            m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotword] INIT_DATA: using cached data, " + listE.size() + " items", null);
        } catch (Throwable th6) {
            m2.n("MicroMsg.FTSGlobalTeachHotSearchData", th6, "refreshData Error", new Object[0]);
            this.f290444c = p0.f327427d;
            this.f290456o = false;
            onDataReady.invoke();
        }
    }

    public final void j() {
        String strT = ((g2) ((z0) n0.c(z0.class))).aa().t("websearch:hotsearch:config", "");
        m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachDataMgr", "getHotSearchConfig: " + strT, null);
        kotlin.jvm.internal.o.d(strT);
        JSONObject jSONObjectF = ii4.a.f(strT);
        if (jSONObjectF != null) {
            String strOptString = jSONObjectF.optString("searchID", "");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            this.f290446e = strOptString;
            String strOptString2 = jSONObjectF.optString("requestId", "");
            kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
            this.f290445d = strOptString2;
            this.f290447f = jSONObjectF.optBoolean("refreshCanShow", false);
            String strOptString3 = jSONObjectF.optString("refreshTitle", "");
            kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
            this.f290448g = strOptString3;
            String strOptString4 = jSONObjectF.optString("refreshDocInfo", "");
            kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
            this.f290449h = strOptString4;
            kotlin.jvm.internal.o.f(jSONObjectF.optString("guessTitle", ""), "optString(...)");
            kotlin.jvm.internal.o.f(jSONObjectF.optString("ctx", ""), "optString(...)");
        }
    }
}
