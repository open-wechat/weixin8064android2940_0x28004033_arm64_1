package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f306823d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f306824e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f306825f;

    public t0(a1 a1Var, long j16, long j17, boolean z16) {
        this.f306825f = a1Var;
        this.f306823d = j16;
        this.f306824e = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$4");
        a1 a1Var = this.f306825f;
        long j16 = this.f306823d;
        if (a1Var.n(j16)) {
            a1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("updatePlayStartTimeImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            HashMap map = (HashMap) a1Var.f306591g;
            b1 b1Var = map.containsKey(Long.valueOf(j16)) ? (b1) map.get(Long.valueOf(j16)) : new b1("timeline");
            nt3.b bVar = b1Var.f306647i;
            if (bVar.f314653g == 0) {
                bVar.f314653g = this.f306824e;
            }
            map.put(Long.valueOf(j16), b1Var);
            SnsMethodCalculate.markEndTimeMs("updatePlayStartTimeImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$4");
    }
}
