package t90;

import com.tencent.mm.autogen.events.FinderPostStatusEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import dl.uc;

/* loaded from: classes4.dex */
public class n4 extends com.tencent.mm.sdk.event.n {
    public n4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        uc ucVar;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.FinderPostFinishListener");
        FinderPostStatusEvent finderPostStatusEvent = (FinderPostStatusEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.FinderPostFinishListener");
        if (rg0.j1.a()) {
            if (finderPostStatusEvent != null && (ucVar = finderPostStatusEvent.f51661g) != null && ucVar.f214234a > 0) {
                ((rd5.t0) rd5.t0.f344539d).g(new m4(this, finderPostStatusEvent));
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.FinderPostFinishListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FinderPostFinishListener", "FinderPostStatusEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.FinderPostFinishListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.FinderPostFinishListener");
        return false;
    }
}
