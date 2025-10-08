package at3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f9161d;

    /* renamed from: e */
    public final /* synthetic */ long f9162e;

    /* renamed from: f */
    public final /* synthetic */ long f9163f;

    /* renamed from: g */
    public final /* synthetic */ f f9164g;

    public d(f fVar, String str, long j16, long j17) {
        this.f9164g = fVar;
        this.f9161d = str;
        this.f9162e = j16;
        this.f9163f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.proxy.AdLandingGeneralVideoProxy$AdLandingVideoCdnCallback$3");
        g.e(this.f9164g.f9168d).f(this.f9161d, this.f9162e, this.f9163f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.proxy.AdLandingGeneralVideoProxy$AdLandingVideoCdnCallback$3");
    }
}
