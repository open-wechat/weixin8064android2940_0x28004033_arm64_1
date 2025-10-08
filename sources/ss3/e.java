package ss3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes4.dex */
public class e implements Runnable {
    public e(f fVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder$1");
        try {
            Context context = a3.f181960a;
            if (w4.y(context)) {
                g.a(1676L, 9L);
                m2.j("AdLandingPageStaticHelper", "network wifi", null);
            } else if (w4.r(context)) {
                g.a(1676L, 10L);
                m2.j("AdLandingPageStaticHelper", "network 5G", null);
            } else if (w4.q(context)) {
                g.a(1676L, 11L);
                m2.j("AdLandingPageStaticHelper", "network 4G", null);
            } else {
                g.a(1676L, 12L);
                m2.j("AdLandingPageStaticHelper", "network other", null);
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPageStaticHelper", "reportEnterNetWorkType, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder$1");
    }
}
