package qy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a */
    public static final b f340926a = new b();

    /* renamed from: b */
    public static int f340927b = 1;

    /* renamed from: c */
    public static long f340928c;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() {
        /*
            r7 = this;
            java.lang.String r0 = "getBrowseEntrance"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.config.SnsStarConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r7.d()
            if (r2 == 0) goto L41
            java.lang.String r2 = "getSettingEntranceConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            java.lang.Class<iw1.e0> r3 = iw1.e0.class
            bv4.m r4 = bv4.n0.c(r3)
            iw1.e0 r4 = (iw1.e0) r4
            iw1.c0 r5 = iw1.c0.clicfg_sns_star_setting
            oy1.e r4 = (oy1.e) r4
            r6 = 1
            boolean r4 = r4.Na(r5, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            if (r4 != 0) goto L42
            java.lang.String r2 = "getBrowseEntranceConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            bv4.m r3 = bv4.n0.c(r3)
            iw1.e0 r3 = (iw1.e0) r3
            iw1.c0 r4 = iw1.c0.clicfg_sns_star_browse
            oy1.e r3 = (oy1.e) r3
            boolean r3 = r3.Na(r4, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            if (r3 == 0) goto L41
            goto L42
        L41:
            r6 = 0
        L42:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "getBrowseEntrance >> "
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            r3 = 0
            java.lang.String r4 = "MicroMsg.SnsStarConfig"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: qy3.b.a():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b() {
        /*
            r6 = this;
            java.lang.String r0 = "getSettingEntrance"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.config.SnsStarConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r6.d()
            if (r2 == 0) goto L29
            java.lang.String r2 = "getSettingEntranceConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            java.lang.Class<iw1.e0> r3 = iw1.e0.class
            bv4.m r3 = bv4.n0.c(r3)
            iw1.e0 r3 = (iw1.e0) r3
            iw1.c0 r4 = iw1.c0.clicfg_sns_star_setting
            oy1.e r3 = (oy1.e) r3
            r5 = 1
            boolean r3 = r3.Na(r4, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            if (r3 == 0) goto L29
            goto L2a
        L29:
            r5 = 0
        L2a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "getSettingEntrance >> "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r3 = 0
            java.lang.String r4 = "MicroMsg.SnsStarConfig"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: qy3.b.b():boolean");
    }

    public final boolean c() {
        SnsMethodCalculate.markStartTimeMs("getSnsStarEnable", "com.tencent.mm.plugin.sns.ui.config.SnsStarConfig");
        boolean z16 = b() || a();
        SnsMethodCalculate.markEndTimeMs("getSnsStarEnable", "com.tencent.mm.plugin.sns.ui.config.SnsStarConfig");
        return z16;
    }

    public final boolean d() {
        SnsMethodCalculate.markStartTimeMs("getStarServerEnable", "com.tencent.mm.plugin.sns.ui.config.SnsStarConfig");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f340928c >= 60000) {
            m2.j("MicroMsg.SnsStarConfig", "getStarServerEnable is time to update", null);
            f340928c = jCurrentTimeMillis;
            f340927b = j1.u().d().r(y2.USERINFO_SNS_SERVER_STAR_ENABLE_INT, 1);
        }
        m2.j("MicroMsg.SnsStarConfig", "getStarServerEnable >> " + f340927b, null);
        boolean z16 = f340927b == 1;
        SnsMethodCalculate.markEndTimeMs("getStarServerEnable", "com.tencent.mm.plugin.sns.ui.config.SnsStarConfig");
        return z16;
    }
}
