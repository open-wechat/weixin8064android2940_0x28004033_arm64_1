package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f306795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f306796e;

    public q0(a1 a1Var, long j16, boolean z16) {
        this.f306796e = a1Var;
        this.f306795d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$1");
        a1 a1Var = this.f306796e;
        long j16 = this.f306795d;
        if (a1Var.n(j16)) {
            a1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("addVideoCountImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            HashMap map = (HashMap) a1Var.f306591g;
            b1 b1Var = map.containsKey(Long.valueOf(j16)) ? (b1) map.get(Long.valueOf(j16)) : new b1("timeline");
            b1Var.f306640b = 1;
            b1Var.f306647i.f314648b++;
            map.put(Long.valueOf(j16), b1Var);
            SnsMethodCalculate.markEndTimeMs("addVideoCountImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$1");
    }
}
