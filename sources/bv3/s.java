package bv3;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class s implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f18334a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18335b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f18336c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f18337d;

    public s(int i16, ImageView imageView, String str) {
        this.f18335b = i16;
        this.f18336c = imageView;
        this.f18337d = str;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$2");
        z.a(this.f18336c, str, 0.0f, false);
        try {
            if (this.f18334a) {
                pw3.l0.k0(this.f18335b, 0);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$2");
        this.f18334a = true;
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$2");
    }

    @Override // mx3.e0
    public void d() {
        ImageView imageView = this.f18336c;
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$2");
        try {
            pw3.l0.k0(this.f18335b, 1);
            imageView.setTag(R.id.n1z, "");
            imageView.setImageDrawable(null);
        } catch (Throwable unused) {
        }
        m2.e("SnsAd.AdImageLoader", "onDownloadError, hash=" + imageView.hashCode() + ", url=" + this.f18337d, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$2");
    }
}
