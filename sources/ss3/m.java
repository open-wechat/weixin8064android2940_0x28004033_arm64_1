package ss3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes3.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f358792d;

    public m(long j16) {
        this.f358792d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsProcessPreloader$1");
        m2.j("AdToolsProcessPreloader", "AdLandingPagesProxy connected, cost=" + (System.currentTimeMillis() - this.f358792d), null);
        ((t0) t0.f344539d).p(new l(this));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsProcessPreloader$1");
    }
}
