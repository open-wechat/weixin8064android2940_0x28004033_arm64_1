package bv3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f18246d;

    /* renamed from: e */
    public final /* synthetic */ d f18247e;

    public c(d dVar, Bitmap bitmap) {
        this.f18247e = dVar;
        this.f18246d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$2$1");
        try {
            this.f18247e.f18250f.setImageBitmap(this.f18246d);
        } catch (Throwable th6) {
            m2.e("SnsAd.AdCdnImageLoaderMM", "setImageBitmapAsync set bitmap, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$2$1");
    }
}
