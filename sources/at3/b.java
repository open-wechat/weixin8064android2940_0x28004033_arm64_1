package at3;

import aw0.f0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import j61.h0;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f9152d;

    /* renamed from: e */
    public final /* synthetic */ long f9153e;

    /* renamed from: f */
    public final /* synthetic */ long f9154f;

    /* renamed from: g */
    public final /* synthetic */ CdnLogic.VideoInfo f9155g;

    /* renamed from: h */
    public final /* synthetic */ f f9156h;

    public b(f fVar, String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        this.f9156h = fVar;
        this.f9152d = str;
        this.f9153e = j16;
        this.f9154f = j17;
        this.f9155g = videoInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.proxy.AdLandingGeneralVideoProxy$AdLandingVideoCdnCallback$1");
        g0.INSTANCE.y(h0.CTRL_INDEX, 27);
        f0 f0VarE = g.e(this.f9156h.f9168d);
        ((MMVideoView) f0VarE).e0(this.f9152d, this.f9153e, this.f9154f, this.f9155g.svrFlag);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.proxy.AdLandingGeneralVideoProxy$AdLandingVideoCdnCallback$1");
    }
}
