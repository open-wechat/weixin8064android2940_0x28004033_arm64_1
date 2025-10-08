package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class n0 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ String f307602a;

    /* renamed from: b */
    public final /* synthetic */ String f307603b;

    /* renamed from: c */
    public final /* synthetic */ o0 f307604c;

    public n0(o0 o0Var, String str, String str2) {
        this.f307604c = o0Var;
        this.f307602a = str;
        this.f307603b = str2;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$6");
        o0.a(this.f307604c, this.f307603b);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 34);
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$6");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$6");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$6");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$6");
        StringBuilder sb6 = new StringBuilder("predownload img err, compType=");
        sb6.append(this.f307602a);
        sb6.append(", url=");
        String str = this.f307603b;
        sb6.append(str);
        m2.e("AdLandingPageResPreloader", sb6.toString(), null);
        o0.a(this.f307604c, str);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$6");
    }
}
