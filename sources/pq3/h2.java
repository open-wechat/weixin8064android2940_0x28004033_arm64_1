package pq3;

import com.tencent.mm.autogen.events.ReturnSnsObjectDetailEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h2 implements com.tencent.mm.sdk.platformtools.d4 {
    public h2(i2 i2Var) {
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        SnsMethodCalculate.markStartTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetSnsObjectDetailListener", "[onTimerExpired] ReturnSnsObjectDetailEvent but SnsObject null", null);
        ReturnSnsObjectDetailEvent returnSnsObjectDetailEvent = new ReturnSnsObjectDetailEvent();
        returnSnsObjectDetailEvent.f52058g.f212437a = null;
        returnSnsObjectDetailEvent.e();
        SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener$1");
        return false;
    }
}
