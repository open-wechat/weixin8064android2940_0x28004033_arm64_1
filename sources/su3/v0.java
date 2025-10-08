package su3;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class v0 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f359193a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f359194b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0 f359195c;

    public v0(x0 x0Var, ImageView imageView, String str) {
        this.f359195c = x0Var;
        this.f359193a = imageView;
        this.f359194b = str;
    }

    @Override // mx3.e0
    public void b(String str) {
        ImageView imageView = this.f359193a;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter$2");
        try {
            String str2 = (String) imageView.getTag(R.id.n1z);
            String strL = x8.K0(str2) ? "" : mx3.t0.l("adId", str2);
            if (!x8.K0(str) && str.equals(strL)) {
                x0 x0Var = this.f359195c;
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
                x0Var.F(imageView, str);
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
                imageView.hashCode();
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.SlideFullCardRecyclerViewAdapter", "onDownloaded, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter$2");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter$2");
        ImageView imageView = this.f359193a;
        imageView.setTag(R.id.n1z, "");
        m2.e("SnsAd.SlideFullCardRecyclerViewAdapter", "onDownloadError, hash = " + imageView.hashCode() + ", url = " + this.f359194b, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter$2");
    }
}
