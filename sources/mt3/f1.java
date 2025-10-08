package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f306673d;

    public f1(i1 i1Var) {
        this.f306673d = i1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr$3");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        i1 i1Var = this.f306673d;
        long j16 = i1Var.f306698e;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        if (jCurrentTimeMillis - j16 >= 60000 || i1.b(i1Var).f402731d.size() > 1000) {
            if (i1.b(i1Var) != null && i1.b(i1Var).f402731d.size() > 0) {
                i1.f(i1Var);
            }
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
            i1Var.f306698e = 0L;
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr$3");
    }
}
