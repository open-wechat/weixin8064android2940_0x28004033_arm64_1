package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mx3.e0 f18252d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f18253e;

    public e(mx3.e0 e0Var, String str) {
        this.f18252d = e0Var;
        this.f18253e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$3");
        this.f18252d.b(this.f18253e);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$3");
    }
}
