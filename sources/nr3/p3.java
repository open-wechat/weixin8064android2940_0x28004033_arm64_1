package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class p3 {
    public static void a(int i16, nx3.n0 n0Var, long j16, int i17, String str) {
        SnsMethodCalculate.markStartTimeMs("reportVideoCompPlayStayTimeDiff", "com.tencent.mm.plugin.sns.ad.helper.AdReportHelper");
        long j17 = i17;
        if (j17 <= j16) {
            SnsMethodCalculate.markEndTimeMs("reportVideoCompPlayStayTimeDiff", "com.tencent.mm.plugin.sns.ad.helper.AdReportHelper");
            return;
        }
        try {
            if (j16 < 0) {
                if (i16 == 61) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 14);
                } else if (i16 == 62) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 17);
                } else if (i16 == 142) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 11);
                }
            } else if (j16 == 0) {
                if (i16 == 61) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 15);
                } else if (i16 == 62) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 18);
                } else if (i16 == 142) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 12);
                }
            } else if (j17 - j16 <= 10) {
                SnsMethodCalculate.markEndTimeMs("reportVideoCompPlayStayTimeDiff", "com.tencent.mm.plugin.sns.ad.helper.AdReportHelper");
                return;
            } else if (i16 == 61) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 16);
            } else if (i16 == 62) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 19);
            } else if (i16 == 142) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 13);
            }
            String str2 = "";
            if (n0Var != null) {
                str2 = n0Var.l() + "|" + n0Var.o();
            }
            if (i16 == 61) {
                pw3.d0.a("landing_page_video_comp_play_exposure_time_diff", "1", i17, (int) j16, str2);
            } else if (i16 == 62) {
                pw3.d0.a("landing_page_video_comp_play_exposure_time_diff", "2", i17, (int) j16, str2);
            } else if (i16 == 142) {
                pw3.d0.a("landing_page_video_comp_play_exposure_time_diff", "0", i17, (int) j16, str2);
            }
            com.tencent.mm.sdk.platformtools.m2.e(str, "playTimeInterval more than compStayTime, videoComp type is " + i16 + ", playTimeInterval is " + i17 + ", compStayTime is " + j16 + ", extra is " + str2, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(str, th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportVideoCompPlayStayTimeDiff", "com.tencent.mm.plugin.sns.ad.helper.AdReportHelper");
    }
}
