package wx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public class q implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f418019a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f418020b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f418021c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f418022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f418023e;

    public q(v vVar, String str, int i16, int i17, String str2) {
        this.f418023e = vVar;
        this.f418019a = str;
        this.f418020b = i16;
        this.f418021c = i17;
        this.f418022d = str2;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$1");
        m2.j("SphereImageView.SphereImageLoader", "loadImage onDownloaded, path=" + str, null);
        new r(this.f418023e, this.f418019a, this.f418020b, this.f418021c, this.f418022d).execute(str);
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$1");
        m2.j("SphereImageView.SphereImageLoader", "onStartDownload", null);
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$1");
        m2.e("SphereImageView.SphereImageLoader", "onDownloadError", null);
        x3.h(new p(this));
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$1");
    }
}
