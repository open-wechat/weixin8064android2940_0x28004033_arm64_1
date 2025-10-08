package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;

/* loaded from: classes4.dex */
public class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f306818d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f306819e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f306820f;

    public s0(a1 a1Var, long j16, long j17) {
        this.f306820f = a1Var;
        this.f306818d = j16;
        this.f306819e = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$3");
        long j16 = this.f306818d;
        a1 a1Var = this.f306820f;
        if (a1Var.n(j16)) {
            a1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("addPlay3sImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            HashSet hashSet = a1Var.f306590f;
            long j17 = this.f306819e;
            if (hashSet.contains(Long.valueOf(j17))) {
                SnsMethodCalculate.markEndTimeMs("addPlay3sImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            } else {
                hashSet.add(Long.valueOf(j17));
                SnsMethodCalculate.markEndTimeMs("addPlay3sImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$3");
    }
}
