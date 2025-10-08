package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class o3 {

    /* renamed from: a, reason: collision with root package name */
    public static final o3 f172977a = new o3();

    /* renamed from: b, reason: collision with root package name */
    public static final rj.j f172978b = new rj.l(10);

    public final String a(long j16) {
        p3 p3Var = (p3) ((com.tencent.mm.sdk.platformtools.u2) f172978b).get(Long.valueOf(j16));
        if (p3Var == null) {
            return null;
        }
        return b(p3Var.f172993a, p3Var.f172994b);
    }

    public final String b(String str, String str2) {
        if (str == null || wk5.n0.K(str)) {
            if (str2 == null || wk5.n0.K(str2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewAdReportHelper", "getAdReportParams null", null);
                return null;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bizInfo", str);
        jSONObject.put("sourceInfo", str2);
        return jSONObject.toString();
    }

    public final void c(long j16, boolean z16) {
        String strA = a(j16);
        if (strA == null) {
            return;
        }
        ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("reportAddDownloadTaskStraightComplete", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
        nr3.z.b(4001009, strA);
        SnsMethodCalculate.markEndTimeMs("reportAddDownloadTaskStraightComplete", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
        if (z16) {
            ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("reportAddDownloadTaskStraightInstallStart", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
            nr3.z.b(4001010, strA);
            SnsMethodCalculate.markEndTimeMs("reportAddDownloadTaskStraightInstallStart", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
        }
    }
}
