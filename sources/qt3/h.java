package qt3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.m0;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f340136a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final rt3.a f340137b;

    static {
        rt3.a aVar = new rt3.a();
        aVar.e(g.f340135d);
        f340137b = aVar;
    }

    public final boolean a(Context context) {
        SnsMethodCalculate.markStartTimeMs("isContextDestroyed", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
        if (!m0.c(context)) {
            SnsMethodCalculate.markEndTimeMs("isContextDestroyed", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
            return false;
        }
        m2.s("TimelineAdExposurePreloader", "activity maybe destroyed", null);
        SnsMethodCalculate.markEndTimeMs("isContextDestroyed", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
        return true;
    }
}
