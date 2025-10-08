package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public class z implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f307678a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f307679b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f307680c;

    public z(e0 e0Var, String str, int i16) {
        this.f307678a = e0Var;
        this.f307679b = str;
        this.f307680c = i16;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$2");
        String str2 = this.f307679b;
        m2.j("MicroMsg.AdLandingPageDownloadFileHelper", " download success for small file %s", str2);
        x3.h(new y(this, str));
        if (this.f307680c == 41) {
            qu3.t.b(0, 0, 0, str2);
            or3.d.d("AdLandingPageDownloadFileHelper_HTTP", str2, str);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$2");
        x3.h(new w(this));
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$2");
        String str = this.f307679b;
        m2.e("MicroMsg.AdLandingPageDownloadFileHelper", " download error for small file %s", str);
        x3.h(new x(this));
        if (this.f307680c == 41) {
            qu3.t.b(1, 0, 0, str);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$2");
    }
}
