package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.autogen.mmdata.rpt.finder_page_exposeStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a */
    public static final i f155097a = new i();

    public static /* synthetic */ void b(i iVar, int i16, int i17, long j16, int i18, String str, int i19, Object obj) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("report$default", "com.tencent.mm.plugin.sns.statistics.FinderReportSns21874");
        iVar.a(i16, i17, (i19 & 4) != 0 ? 0L : j16, (i19 & 8) != 0 ? -1 : i18, (i19 & 16) != 0 ? "" : str);
        SnsMethodCalculate.markEndTimeMs("report$default", "com.tencent.mm.plugin.sns.statistics.FinderReportSns21874");
    }

    public final void a(int i16, int i17, long j16, int i18, String finderContextId) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.statistics.FinderReportSns21874");
        kotlin.jvm.internal.o.g(finderContextId, "finderContextId");
        finder_page_exposeStruct finder_page_exposestruct = new finder_page_exposeStruct();
        finder_page_exposestruct.f60200d = finder_page_exposestruct.b("sessionid", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya(), true);
        finder_page_exposestruct.f60202f = finder_page_exposestruct.b("commentscene", String.valueOf(i16), true);
        finder_page_exposestruct.f60203g = i17;
        finder_page_exposestruct.f60204h = finder_page_exposestruct.b("event_time", String.valueOf(System.currentTimeMillis()), true);
        finder_page_exposestruct.f60205i = finder_page_exposestruct.b("finderusername", ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(null), true);
        finder_page_exposestruct.f60209m = j16;
        finder_page_exposestruct.f60201e = finder_page_exposestruct.b("findercontextid", finderContextId, true);
        if (i18 != -1 && i17 == 1) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("nextstep", i18);
            finder_page_exposestruct.f60206j = finder_page_exposestruct.b("udf_kv", jSONObject.toString(), true);
        }
        finder_page_exposestruct.k();
        m2.j("MicroMsg.FinderReportSns21874", "FinderReportSns21874 report scene:" + i16 + " eventCode:" + i17, null);
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.statistics.FinderReportSns21874");
    }
}
