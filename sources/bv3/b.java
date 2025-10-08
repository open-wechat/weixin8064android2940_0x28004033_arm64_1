package bv3;

import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class b implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f18243a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18244b;

    public b(WeakReference weakReference, String str) {
        this.f18243a = weakReference;
        this.f18244b = str;
    }

    @Override // mx3.e0
    public void b(String str) {
        ImageView imageView;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$1");
        try {
            imageView = (ImageView) this.f18243a.get();
        } catch (Throwable th6) {
            m2.e("SnsAd.AdCdnImageLoaderMM", "onDownloaded, exp=" + th6.toString(), null);
        }
        if (imageView == null) {
            m2.s("SnsAd.AdCdnImageLoaderMM", "imageViewRef released", null);
            SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$1");
            return;
        }
        String str2 = (String) imageView.getTag(R.id.n1z);
        String strL = TextUtils.isEmpty(str2) ? "" : mx3.t0.l("adId_mm", str2);
        if (!TextUtils.isEmpty(str) && str.equals(strL)) {
            String str3 = this.f18244b;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            SnsMethodCalculate.markStartTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            ((rd5.t0) rd5.t0.f344539d).g(new d(str, str3, imageView));
            SnsMethodCalculate.markEndTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$1");
        ImageView imageView = (ImageView) this.f18243a.get();
        if (imageView == null) {
            m2.s("SnsAd.AdCdnImageLoaderMM", "imageViewRef released", null);
            SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$1");
            return;
        }
        imageView.setTag(R.id.n1z, "");
        imageView.setImageDrawable(null);
        m2.e("SnsAd.AdCdnImageLoaderMM", "onDownloadError, hash=" + imageView.hashCode() + ", url=" + this.f18244b, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$1");
    }
}
