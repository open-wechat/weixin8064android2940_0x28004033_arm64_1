package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f306848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f306849e;

    public v0(a1 a1Var, long j16) {
        this.f306849e = a1Var;
        this.f306848d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$6");
        b1 b1Var = (b1) ((HashMap) this.f306849e.f306591g).get(Long.valueOf(this.f306848d));
        if (b1Var != null) {
            SnsMethodCalculate.markStartTimeMs("onStartPlay", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
            b1Var.a();
            SnsMethodCalculate.markEndTimeMs("onStartPlay", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$6");
    }
}
