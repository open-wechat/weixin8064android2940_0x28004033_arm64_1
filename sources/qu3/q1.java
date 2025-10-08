package qu3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.w6;
import wq4.q84;

/* loaded from: classes4.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q84 f340369e;

    public q1(String str, q84 q84Var) {
        this.f340368d = str;
        this.f340369e = q84Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q84 q84Var = this.f340369e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$1");
        try {
            m2.j("TimeLineAdPreloadHelper", "adVideoPreload, timeline offlineVideo, snsId=" + this.f340368d + ", mediaId=" + q84Var.f408099d, null);
            l4.Zb().d(q84Var, 4, null, w6.f183865k);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 33);
        } catch (Throwable th6) {
            m2.e("TimeLineAdPreloadHelper", "adVideoPreload, timeline offlineVideo exp=" + th6.toString(), null);
            pw3.p.c("TimeLineAdPreloadHelper, adVideoPreload", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$1");
    }
}
