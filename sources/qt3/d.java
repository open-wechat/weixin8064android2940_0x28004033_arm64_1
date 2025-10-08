package qt3;

import android.content.Context;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.p;
import pw3.x0;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f340128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f340129e;

    public d(Context context, SnsInfo snsInfo) {
        this.f340128d = context;
        this.f340129e = snsInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strF;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader$preload$1");
        e eVar = e.f340130a;
        Context context = this.f340128d;
        SnsInfo snsInfo = this.f340129e;
        SnsMethodCalculate.markStartTimeMs("access$doPreload", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
        SnsMethodCalculate.markStartTimeMs("doPreload", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
        try {
            String strY0 = x0.y0(snsInfo);
            strF = qs3.j.f();
            m2.j("AdVangoghCanvasPreloader", "doPreload, snsId=" + strY0 + ", libVersion=" + strF, null);
        } catch (Throwable th6) {
            p.c("TimelineAdPreloader preloadLiteApp", th6);
        }
        if (LiteAppCenter.versionGreater(strF, "1.19.1")) {
            rt3.a aVar = e.f340131b;
            if (eVar.a(context, aVar.b(snsInfo.getAdXml()))) {
                m2.j("AdVangoghCanvasPreloader", "preload liteApp succ in adXml", null);
                SnsMethodCalculate.markEndTimeMs("doPreload", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
            } else {
                if (eVar.a(context, aVar.b(snsInfo.getAdInfo()))) {
                    m2.j("AdVangoghCanvasPreloader", "preload liteApp succ in adInfo", null);
                }
                SnsMethodCalculate.markEndTimeMs("doPreload", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
            }
        } else {
            m2.e("AdVangoghCanvasPreloader", "libVersion=" + strF + " not greater than min=1.19.1", null);
            SnsMethodCalculate.markEndTimeMs("doPreload", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
        }
        SnsMethodCalculate.markEndTimeMs("access$doPreload", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader$preload$1");
    }
}
