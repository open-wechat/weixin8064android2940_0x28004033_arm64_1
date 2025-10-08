package tr3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import nr3.h;
import pw3.d0;
import pw3.p;

/* loaded from: classes4.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f366744d;

    public e(f fVar) {
        this.f366744d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$reportAdCount$1");
        f fVar = this.f366744d;
        try {
            int iG0 = l4.Ba().G0();
            boolean zD = h.f313653a.d();
            m2.j(f.C3(fVar), "reportAdCount, count=" + iG0 + ", isCleanEnable=" + zD, null);
            d0.a("ad_pull_session", "adCountInDB", iG0, zD ? 1 : 0, "1");
        } catch (Throwable th6) {
            p.c("SnsAdSession_reportAdCount", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$reportAdCount$1");
    }
}
