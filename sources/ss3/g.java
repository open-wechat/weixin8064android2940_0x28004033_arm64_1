package ss3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static int f358784a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f358785b = new HashMap();

    public static void a(long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
        SnsMethodCalculate.markStartTimeMs("idkeyReport", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
        g0.INSTANCE.z(j16, j17);
        SnsMethodCalculate.markEndTimeMs("idkeyReport", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
    }

    public static void b(long j16, long j17, long j18) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
        SnsMethodCalculate.markStartTimeMs("idkeyReport", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
        if (j18 > 0) {
            g0.INSTANCE.B(j16, j17, j18);
        }
        SnsMethodCalculate.markEndTimeMs("idkeyReport", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c() {
        /*
            java.lang.String r0 = "AdLandingPageStaticHelper"
            java.lang.String r1 = "getExptEnable called"
            java.lang.String r2 = "enableReportRvPerformance"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 0
            r5 = 0
            java.lang.Class<iw1.e0> r6 = iw1.e0.class
            bv4.m r6 = bv4.n0.c(r6)     // Catch: java.lang.Throwable -> L2f
            iw1.e0 r6 = (iw1.e0) r6     // Catch: java.lang.Throwable -> L2f
            iw1.d0 r7 = iw1.d0.clicfg_sns_ad_timeline_performance_report_android     // Catch: java.lang.Throwable -> L2f
            oy1.e r6 = (oy1.e) r6     // Catch: java.lang.Throwable -> L2f
            int r6 = r6.sa(r7, r5)     // Catch: java.lang.Throwable -> L2f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L2d
            r7.append(r6)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L2d
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Throwable -> L2d
            goto L42
        L2d:
            r1 = move-exception
            goto L31
        L2f:
            r1 = move-exception
            r6 = r5
        L31:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "getExptEnable, exp="
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)
        L42:
            if (r6 <= 0) goto L45
            r5 = 1
        L45:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ss3.g.c():boolean");
    }
}
