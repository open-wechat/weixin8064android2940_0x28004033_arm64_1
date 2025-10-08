package bv3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;

/* loaded from: classes3.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f18282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f18283e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f18284f;

    public i(String str, String str2, l lVar) {
        this.f18282d = str;
        this.f18283e = str2;
        this.f18284f = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$6");
        try {
            Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f18282d, null);
            if (bitmapF == null || bitmapF.isRecycled()) {
                m2.s("SnsAd.AdCdnImageLoaderMM", "loadImageAsync, setImageBitmapAsync bitmap is not exist and imgUrl is " + this.f18283e, null);
            } else {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
                Object obj = m.f18311a;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
                ((u2) obj).put(this.f18283e, bitmapF);
                m2.j("SnsAd.AdCdnImageLoaderMM", "loadImageAsync, setImageBitmapAsync bitmap is exist and imgUrl is " + this.f18283e, null);
                ((rd5.t0) rd5.t0.f344539d).B(new h(this, bitmapF));
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.AdCdnImageLoaderMM", "setImageBitmapAsync decode bitmap, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$6");
    }
}
