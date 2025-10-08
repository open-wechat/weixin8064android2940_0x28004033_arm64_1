package bv3;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import qu3.b2;

/* loaded from: classes3.dex */
public class v extends b2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18347b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f18348c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f18349d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ImageView imageView, String str, float f16, boolean z16) {
        super(imageView);
        this.f18347b = str;
        this.f18348c = f16;
        this.f18349d = z16;
    }

    @Override // qu3.b2, mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$4");
        try {
            WeakReference weakReference = this.f340255a;
            if (weakReference != null) {
                ImageView imageView = (ImageView) weakReference.get();
                if (imageView != null) {
                    imageView.hashCode();
                    z.a(imageView, str, this.f18348c, this.f18349d);
                } else {
                    m2.e("SnsAd.AdImageLoader", "onDownloaded, realImageView==null", null);
                }
            } else {
                m2.e("SnsAd.AdImageLoader", "onDownloaded, imgViewRef==null", null);
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.AdImageLoader", "loadImageByCdn, onDownloaded, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$4");
    }

    @Override // qu3.b2, mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$4");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$4");
    }

    @Override // qu3.b2, mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$4");
        WeakReference weakReference = this.f340255a;
        if (weakReference != null) {
            ImageView imageView = (ImageView) weakReference.get();
            if (imageView != null) {
                imageView.setTag(R.id.n1z, "");
                m2.e("SnsAd.AdImageLoader", "onDownloadError, hash=" + imageView.hashCode() + ", url=" + this.f18347b, null);
            } else {
                m2.e("SnsAd.AdImageLoader", "onDownloadError, realImageView==null", null);
            }
        } else {
            m2.e("SnsAd.AdImageLoader", "onDownloadError, imgViewRef==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$4");
    }
}
