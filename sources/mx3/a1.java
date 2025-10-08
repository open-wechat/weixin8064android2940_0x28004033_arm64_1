package mx3;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.x4;

/* loaded from: classes4.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x4 f307508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f307509e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f307510f;

    public a1(x4 x4Var, String str, boolean z16) {
        this.f307508d = x4Var;
        this.f307509e = str;
        this.f307510f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strT0;
        sq3.b adPreloadConfig;
        boolean z16 = this.f307510f;
        x4 x4Var = this.f307508d;
        String str = this.f307509e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper$1");
        try {
            strT0 = pw3.x0.t0(x4Var.f413981d.f407656d.Id);
        } catch (Throwable unused) {
            strT0 = "";
        }
        try {
            adPreloadConfig = new ADInfo(yy0.j1.g(x4Var.f413982e)).getAdPreloadConfig();
        } catch (Throwable th6) {
            m2.e("AdLandingPagesPreDownloadResHelper", "parse adInfo exp=" + th6.toString(), null);
            adPreloadConfig = null;
        }
        StringBuilder sb6 = new StringBuilder("preDownloadAdLandingPages, preloadConfig=");
        sb6.append(adPreloadConfig == null ? "null" : adPreloadConfig.toString());
        m2.j("AdLandingPagesPreDownloadResHelper", sb6.toString(), null);
        try {
            if (new ADXml(str).isLandingPagesAd() && z0.u(str)) {
                int i16 = z16 ? 6 : 0;
                m2.j("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPages, scene=" + i16 + ", snsId=" + strT0, null);
                o0.g().o(str, gl.m.COL_ADXML, adPreloadConfig, i16);
            }
        } catch (Throwable th7) {
            m2.e("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPages, exp=" + th7.toString() + ", snsId=" + strT0, null);
        }
        try {
            String gestureCanvasInfo = ADXml.getGestureCanvasInfo(str);
            if (z0.u(gestureCanvasInfo)) {
                int i17 = z16 ? 7 : 1;
                m2.j("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPages for gestureAdXml, scene=" + i17 + ", snsId=" + strT0, null);
                o0.g().o(gestureCanvasInfo, gl.m.COL_ADXML, adPreloadConfig, i17);
            }
        } catch (Throwable th8) {
            m2.e("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPages for gestureAdXml, exp=" + th8.toString() + ", snsId=" + strT0, null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper$1");
    }
}
