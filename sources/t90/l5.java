package t90;

import com.tencent.mm.autogen.events.UpdateSnsHeaderNotiftyListEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class l5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f362533d;

    public l5(m5 m5Var, long j16) {
        this.f362533d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.feature.sns.listener.ResendSnsListener$1");
        com.tencent.mm.plugin.sns.model.s5.q((int) this.f362533d);
        com.tencent.mm.plugin.sns.model.l4.Vc().d();
        new UpdateSnsHeaderNotiftyListEvent().e();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.feature.sns.listener.ResendSnsListener$1");
    }
}
