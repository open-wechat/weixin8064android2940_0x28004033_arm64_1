package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class k implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f340330a;

    public k(WeakReference weakReference) {
        this.f340330a = weakReference;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadImgForAdLandingPages$callbackRef$1");
        mx3.e0 e0Var = (mx3.e0) this.f340330a.get();
        if (e0Var != null) {
            e0Var.b(str);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadImgForAdLandingPages$callbackRef$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadImgForAdLandingPages$callbackRef$1");
        mx3.e0 e0Var = (mx3.e0) this.f340330a.get();
        if (e0Var != null) {
            e0Var.c();
        }
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadImgForAdLandingPages$callbackRef$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadImgForAdLandingPages$callbackRef$1");
        mx3.e0 e0Var = (mx3.e0) this.f340330a.get();
        if (e0Var != null) {
            e0Var.d();
        }
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadImgForAdLandingPages$callbackRef$1");
    }
}
