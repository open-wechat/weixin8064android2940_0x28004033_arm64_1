package ld2;

import com.tencent.mm.autogen.mmdata.rpt.KMusicSdkDataReportStruct;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public static final l1 f297701a = new l1();

    public final void a(k1 reportType, Map map) {
        String string;
        kotlin.jvm.internal.o.g(reportType, "reportType");
        kotlin.jvm.internal.o.g(map, "map");
        JSONObject jSONObjectA = yh.l0.a(map);
        StringBuilder sb6 = new StringBuilder("reportKv type: ");
        int i16 = reportType.f297695d;
        sb6.append(i16);
        sb6.append(" json: ");
        sb6.append(jSONObjectA);
        com.tencent.mm.sdk.platformtools.m2.j("KTVReportUtil", sb6.toString(), null);
        KMusicSdkDataReportStruct kMusicSdkDataReportStruct = new KMusicSdkDataReportStruct();
        kMusicSdkDataReportStruct.f55715d = i16;
        kMusicSdkDataReportStruct.f55716e = kMusicSdkDataReportStruct.b("Result", (jSONObjectA == null || (string = jSONObjectA.toString()) == null) ? "" : wk5.i0.r(string, ",", ";", false), true);
        kMusicSdkDataReportStruct.k();
    }
}
