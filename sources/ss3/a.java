package ss3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f358756d;

    public a(boolean z16) {
        this.f358756d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$CacheHitStaticHelper$1");
        try {
            int i16 = g.f358784a;
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
            SnsMethodCalculate.markStartTimeMs("isWifi", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
            boolean zY = w4.y(a3.f181960a);
            SnsMethodCalculate.markEndTimeMs("isWifi", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
            boolean z16 = this.f358756d;
            if (zY) {
                if (z16) {
                    g.a(1676L, 1L);
                } else {
                    g.a(1676L, 2L);
                }
            } else if (z16) {
                g.a(1676L, 3L);
            } else {
                g.a(1676L, 4L);
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPageStaticHelper.CacheHitStaticHelper", "reportImageCacheHit exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$CacheHitStaticHelper$1");
    }
}
