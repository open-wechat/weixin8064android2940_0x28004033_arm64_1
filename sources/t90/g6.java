package t90;

import com.tencent.mm.autogen.events.ChattingUIStatusEvent;
import com.tencent.mm.plugin.sns.model.n7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public class g6 extends com.tencent.mm.sdk.event.n {
    public g6() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListener");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListener");
        n7 n7VarDd = com.tencent.mm.plugin.sns.model.l4.dd();
        n7VarDd.f154765h = ((ChattingUIStatusEvent) iEvent).f51392g.f213378a;
        if ((n7VarDd.f154766i && !zw3.a.a()) || n7VarDd.f154765h) {
            n7VarDd.v();
        }
        if (!n7VarDd.f154765h && !n7VarDd.f154766i) {
            n7VarDd.u();
        }
        aw0.a2 a2VarMa = aw0.m2.ma();
        boolean z16 = n7VarDd.f154765h;
        a2VarMa.f9681e = z16;
        if (z16) {
            a2VarMa.g();
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(new aw0.x1(a2VarMa));
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListener");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListener");
        return false;
    }
}
