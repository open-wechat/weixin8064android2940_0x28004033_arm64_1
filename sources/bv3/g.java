package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class g implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f18267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18268b;

    public g(l lVar, String str) {
        this.f18267a = lVar;
        this.f18268b = str;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$5");
        try {
            m2.j("SnsAd.AdCdnImageLoaderMM", "loadImageAsync, onDownloaded and imageUrl is " + this.f18268b, null);
            String str2 = this.f18268b;
            l lVar = this.f18267a;
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            SnsMethodCalculate.markStartTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            ((rd5.t0) rd5.t0.f344539d).g(new i(str, str2, lVar));
            SnsMethodCalculate.markEndTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        } catch (Throwable th6) {
            m2.e("SnsAd.AdCdnImageLoaderMM", "loadImageAsync, onDownloaded, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$5");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$5");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$5");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$5");
        l lVar = this.f18267a;
        lVar.a(null, false);
        m2.e("SnsAd.AdCdnImageLoaderMM", "loadImageAsync, onDownloadError, hash=" + lVar.hashCode() + ", url=" + this.f18268b, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$5");
    }
}
