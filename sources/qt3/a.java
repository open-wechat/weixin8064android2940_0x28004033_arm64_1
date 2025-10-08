package qt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import mx3.e0;

/* loaded from: classes3.dex */
public class a implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f340126a;

    public a(String str) {
        this.f340126a = str;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.preload.AdClickInfoPreloadHelper$1");
        m2.j("AdClickInfoPreloadHelper", "preloadOpenAppHalfScreenInfo, appImageUrl preload success: " + this.f340126a, null);
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.preload.AdClickInfoPreloadHelper$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.preload.AdClickInfoPreloadHelper$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.preload.AdClickInfoPreloadHelper$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.preload.AdClickInfoPreloadHelper$1");
        m2.e("AdClickInfoPreloadHelper", "preloadOpenAppHalfScreenInfo, appImageUrl preload failed: " + this.f340126a, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.preload.AdClickInfoPreloadHelper$1");
    }
}
