package bv3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;

/* loaded from: classes3.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f18248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f18249e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f18250f;

    public d(String str, String str2, ImageView imageView) {
        this.f18248d = str;
        this.f18249e = str2;
        this.f18250f = imageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$2");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f18248d, options);
            or3.a.c(this.f18249e, bitmapF, options);
            if (bitmapF != null && !bitmapF.isRecycled()) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
                Object obj = m.f18311a;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
                ((u2) obj).put(this.f18249e, bitmapF);
                ((rd5.t0) rd5.t0.f344539d).B(new c(this, bitmapF));
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.AdCdnImageLoaderMM", "setImageBitmapAsync decode bitmap, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$2");
    }
}
