package qu3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes4.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f340328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f340329e;

    public j0(SnsInfo snsInfo, List list) {
        this.f340328d = snsInfo;
        this.f340329e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMiniShopPreloadHelper$preload$1");
        SnsInfo snsInfo = this.f340328d;
        List list = this.f340329e;
        try {
            Context context = a3.f181960a;
            if (context != null) {
                m2.j("AdMiniShopPreloadHelper", "start preload, snsId = " + pw3.x0.t0(snsInfo.field_snsId), null);
                k0.a(k0.f340331a, list, context);
            }
        } catch (Throwable th6) {
            pw3.p.c("AdMiniShopPreloadHelper", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMiniShopPreloadHelper$preload$1");
    }
}
