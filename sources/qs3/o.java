package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.List;
import mx3.t0;

/* loaded from: classes3.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f339577d;

    public o(String str) {
        this.f339577d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$preload$1");
        s sVar = s.f339586a;
        String str = this.f339577d;
        SnsMethodCalculate.markStartTimeMs("access$preloadInternal", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
        SnsMethodCalculate.markStartTimeMs("preloadInternal", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
        try {
            m2.j("SnsAd.VangoghResPreloader", "it is going to preload some res!", null);
            List listB = sVar.b(str);
            if (!listB.isEmpty()) {
                int size = listB.size();
                boolean zY = w4.y(a3.f181960a);
                int i16 = zY ? 20 : 5;
                m2.j("SnsAd.VangoghResPreloader", "the preload node size is " + size + ", iswifi = " + zY + ", max count is " + i16, null);
                for (int i17 = 0; i17 < size && i17 < i16; i17++) {
                    n nVar = (n) listB.get(i17);
                    nVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
                    SnsMethodCalculate.markEndTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
                    t0.d("adId", nVar.f339573a, new m(nVar));
                }
            }
        } catch (Throwable th6) {
            m2.j("SnsAd.VangoghResPreloader", "there is an exception: " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("preloadInternal", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
        SnsMethodCalculate.markEndTimeMs("access$preloadInternal", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$preload$1");
    }
}
