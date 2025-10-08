package at3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import j61.h0;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f9165d;

    /* renamed from: e */
    public final /* synthetic */ int f9166e;

    /* renamed from: f */
    public final /* synthetic */ f f9167f;

    public e(f fVar, String str, int i16) {
        this.f9167f = fVar;
        this.f9165d = str;
        this.f9166e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.proxy.AdLandingGeneralVideoProxy$AdLandingVideoCdnCallback$4");
        g0.INSTANCE.y(h0.CTRL_INDEX, 31);
        g.e(this.f9167f.f9168d).n(this.f9165d, this.f9166e);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.proxy.AdLandingGeneralVideoProxy$AdLandingVideoCdnCallback$4");
    }
}
