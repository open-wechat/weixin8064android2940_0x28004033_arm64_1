package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import q90.t4;
import r90.p4;

/* loaded from: classes4.dex */
public abstract class u1 {
    public static void a(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("kv", "com.tencent.mm.plugin.sns.ad.model.TimelineAdTestReporter");
        b(i16, i17, 0);
        SnsMethodCalculate.markEndTimeMs("kv", "com.tencent.mm.plugin.sns.ad.model.TimelineAdTestReporter");
    }

    public static void b(int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("kv", "com.tencent.mm.plugin.sns.ad.model.TimelineAdTestReporter");
        try {
            d(((t4) ((p4) bv4.n0.c(p4.class))).Ca(), i16, i17, i18, "");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("kv", "com.tencent.mm.plugin.sns.ad.model.TimelineAdTestReporter");
    }

    public static void c(int i16, int i17, int i18, String str) {
        SnsMethodCalculate.markStartTimeMs("kv", "com.tencent.mm.plugin.sns.ad.model.TimelineAdTestReporter");
        try {
            d(((t4) ((p4) bv4.n0.c(p4.class))).Ca(), i16, i17, i18, str);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("kv", "com.tencent.mm.plugin.sns.ad.model.TimelineAdTestReporter");
    }

    public static void d(boolean z16, int i16, int i17, int i18, String str) {
        SnsMethodCalculate.markStartTimeMs("kv", "com.tencent.mm.plugin.sns.ad.model.TimelineAdTestReporter");
        m2.j("TimelineAdTestReporter", "kv, isImproveUI=" + z16 + ", actionType=" + i16 + ", v1=" + i17 + ", v2=" + i18 + ", extra=" + str, null);
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_improve_ad_report_enable, false)) {
            SnsMethodCalculate.markEndTimeMs("kv", "com.tencent.mm.plugin.sns.ad.model.TimelineAdTestReporter");
        } else {
            try {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.E(28552, Integer.valueOf(z16 ? 1 : 0), Integer.valueOf(i18), Integer.valueOf(i16), Integer.valueOf(i17), str);
            } catch (Throwable unused) {
            }
            SnsMethodCalculate.markEndTimeMs("kv", "com.tencent.mm.plugin.sns.ad.model.TimelineAdTestReporter");
        }
    }
}
