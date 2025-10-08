package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class l0 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ nx3.z f307594a;

    /* renamed from: b */
    public final /* synthetic */ o0 f307595b;

    public l0(o0 o0Var, nx3.z zVar) {
        this.f307595b = o0Var;
        this.f307594a = zVar;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$4");
        o0.a(this.f307595b, this.f307594a.F);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 10);
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$4");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$4");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$4");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$4");
        StringBuilder sb6 = new StringBuilder("pre download sight by cdn error:");
        nx3.z zVar = this.f307594a;
        sb6.append(zVar.F);
        m2.e("AdLandingPageResPreloader", sb6.toString(), null);
        o0.a(this.f307595b, zVar.F);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$4");
    }
}
