package bv3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f18269d;

    /* renamed from: e */
    public final /* synthetic */ i f18270e;

    public h(i iVar, Bitmap bitmap) {
        this.f18270e = iVar;
        this.f18269d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$6$1");
        this.f18270e.f18284f.a(this.f18269d, true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$6$1");
    }
}
