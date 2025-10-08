package fs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.ad.RepairerConfigAdLandingPageRunInMp;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import java.util.List;
import ph5.c0;
import pw3.l0;
import v55.c1;

/* loaded from: classes4.dex */
public abstract class g {

    /* renamed from: a */
    public static final List f233176a = c0.i("136", "146", "147");

    public static final boolean a() {
        SnsMethodCalculate.markStartTimeMs("isExpUseMMLandingPage", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageUtils");
        if (l0.W() && c1.f378898a.g(new RepairerConfigAdLandingPageRunInMp()) == 1) {
            m2.s("AdLandingPageUtils", "isExpUseMMLandingPage, debugCfg==1", null);
            SnsMethodCalculate.markEndTimeMs("isExpUseMMLandingPage", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageUtils");
            return true;
        }
        int iL0 = l0.l0(d0.clicfg_ad_use_mp_landingpage, 0);
        m2.j("AdLandingPageUtils", "isExpUseMMLandingPage, expValue=" + iL0, null);
        boolean z16 = iL0 > 0;
        SnsMethodCalculate.markEndTimeMs("isExpUseMMLandingPage", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageUtils");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01a9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(android.content.Context r26, android.content.Intent r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fs3.g.b(android.content.Context, android.content.Intent, java.lang.String):void");
    }
}
