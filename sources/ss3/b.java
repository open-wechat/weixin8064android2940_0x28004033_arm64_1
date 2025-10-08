package ss3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f358757d;

    public b(boolean z16) {
        this.f358757d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$CacheHitStaticHelper$2");
        try {
            int i16 = g.f358784a;
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
            SnsMethodCalculate.markStartTimeMs("isWifi", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
            boolean zY = w4.y(a3.f181960a);
            SnsMethodCalculate.markEndTimeMs("isWifi", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
            boolean z16 = this.f358757d;
            if (zY) {
                if (z16) {
                    g.a(1676L, 5L);
                } else {
                    g.a(1676L, 6L);
                }
            } else if (z16) {
                g.a(1676L, 7L);
            } else {
                g.a(1676L, 8L);
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPageStaticHelper.CacheHitStaticHelper", "reportSightCacheHit exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$CacheHitStaticHelper$2");
    }
}
