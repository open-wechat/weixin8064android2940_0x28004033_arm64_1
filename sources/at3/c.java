package at3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import j61.h0;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f9157d;

    /* renamed from: e */
    public final /* synthetic */ long f9158e;

    /* renamed from: f */
    public final /* synthetic */ long f9159f;

    /* renamed from: g */
    public final /* synthetic */ f f9160g;

    public c(f fVar, String str, long j16, long j17) {
        this.f9160g = fVar;
        this.f9157d = str;
        this.f9158e = j16;
        this.f9159f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.proxy.AdLandingGeneralVideoProxy$AdLandingVideoCdnCallback$2");
        g0.INSTANCE.y(h0.CTRL_INDEX, 29);
        g.e(this.f9160g.f9168d).onDataAvailable(this.f9157d, this.f9158e, this.f9159f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.proxy.AdLandingGeneralVideoProxy$AdLandingVideoCdnCallback$2");
    }
}
