package bv3;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class r implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f18332a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18333b;

    public r(ImageView imageView, String str) {
        this.f18332a = imageView;
        this.f18333b = str;
    }

    @Override // mx3.e0
    public void b(String str) {
        ImageView imageView = this.f18332a;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$1");
        try {
            String str2 = (String) imageView.getTag(R.id.n1z);
            String strL = TextUtils.isEmpty(str2) ? "" : mx3.t0.l("adId", str2);
            if (!TextUtils.isEmpty(str) && str.equals(strL)) {
                Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null);
                if (bitmapF != null) {
                    imageView.setImageBitmap(bitmapF);
                    imageView.hashCode();
                } else {
                    m2.e("SnsAd.AdImageLoader", "onDownloaded, bitmap==null", null);
                }
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.AdImageLoader", "onDownloaded, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$1");
        ImageView imageView = this.f18332a;
        imageView.setTag(R.id.n1z, "");
        m2.e("SnsAd.AdImageLoader", "onDownloadError, hash=" + imageView.hashCode() + ", url=" + this.f18333b, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$1");
    }
}
