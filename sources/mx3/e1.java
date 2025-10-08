package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f307525d;

    public e1(String str) {
        this.f307525d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper$5");
        String str = this.f307525d;
        sq3.b bVar = null;
        if (z0.u(str)) {
            SnsMethodCalculate.markStartTimeMs("isJsApiPreload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            try {
                int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_landing_page_forbid_jsapi_preload, 1);
                m2.j("AdLandingPageResPreloader", "adVideoPreload, isJsApiPreload, cfg=" + iSa, null);
                z16 = iSa == 1;
                SnsMethodCalculate.markEndTimeMs("isJsApiPreload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            } catch (Throwable th6) {
                m2.e("AdLandingPageResPreloader", "isJsApiPreload, exp=" + th6.toString(), null);
                SnsMethodCalculate.markEndTimeMs("isJsApiPreload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
                z16 = false;
            }
            if (z16) {
                m2.j("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPagesForJsapiPreload", null);
            } else {
                m2.j("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPagesForJsapiPreload\uff0cforbid preload video", null);
                bVar = new sq3.b();
                bVar.f357979c = true;
                bVar.f357980d = 0;
            }
            o0.g().o(str, gl.m.COL_ADXML, bVar, 8);
        } else {
            m2.s("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPagesForJsapiPreload, inValidCanvas", null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper$5");
    }
}
