package ss3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f358758d;

    public c(d dVar) {
        this.f358758d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f358758d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$ComponentStaticBuilder$1");
        try {
            g.b(1673L, 1L, dVar.f358759a);
            g.b(1673L, 2L, dVar.f358760b);
            g.b(1673L, 3L, dVar.f358761c);
            g.b(1673L, 4L, dVar.f358762d);
            g.b(1673L, 5L, dVar.f358763e);
            g.b(1673L, 15L, dVar.f358764f);
            StringBuilder sb6 = new StringBuilder("imgCnt=");
            sb6.append(dVar.f358759a);
            sb6.append(", sightCnt=");
            sb6.append(dVar.f358760b);
            sb6.append(", streamCnt=");
            sb6.append(dVar.f358761c);
            sb6.append(", commVideoCnt=");
            sb6.append(dVar.f358762d);
            sb6.append(", total=");
            sb6.append(dVar.f358763e);
            sb6.append(", normalTotal=");
            sb6.append(dVar.f358764f);
            sb6.append("|fpImgCnt=");
            sb6.append(dVar.f358765g);
            sb6.append(", fpSightCnt=");
            sb6.append(dVar.f358766h);
            sb6.append(", fpStreamCnt=");
            sb6.append(dVar.f358767i);
            sb6.append(", fpCommVideoCnt=");
            sb6.append(dVar.f358768j);
            sb6.append(", fpTotal=");
            sb6.append(dVar.f358769k);
            sb6.append(", fpNormalTotal=");
            sb6.append(dVar.f358770l);
        } catch (Throwable th6) {
            m2.e("AdLandingPageStaticHelper.ComponentStaticBuilder", "report exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$ComponentStaticBuilder$1");
    }
}
