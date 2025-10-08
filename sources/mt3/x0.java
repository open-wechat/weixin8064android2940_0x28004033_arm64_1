package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f306858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f306859e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f306860f;

    public x0(a1 a1Var, long j16, long j17) {
        this.f306860f = a1Var;
        this.f306858d = j16;
        this.f306859e = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$8");
        b1 b1Var = (b1) this.f306860f.f306591g.get(Long.valueOf(this.f306858d));
        if (b1Var != null) {
            b1Var.f306651m = this.f306859e;
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$8");
    }
}
