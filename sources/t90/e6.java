package t90;

import com.tencent.mm.autogen.events.SnsTimelineUIStatusEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public class e6 extends com.tencent.mm.sdk.event.n {
    public e6() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListener");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListener");
        com.tencent.mm.plugin.sns.model.h6 h6VarSa = com.tencent.mm.plugin.sns.model.l4.Sa();
        boolean zBooleanValue = ((SnsTimelineUIStatusEvent) iEvent).f52185g.f214785a.booleanValue();
        h6VarSa.getClass();
        SnsMethodCalculate.markStartTimeMs("setIsInSnsTimeline", "com.tencent.mm.plugin.sns.model.SnsPreTimelineService");
        h6VarSa.f154455c = zBooleanValue;
        SnsMethodCalculate.markEndTimeMs("setIsInSnsTimeline", "com.tencent.mm.plugin.sns.model.SnsPreTimelineService");
        com.tencent.mm.plugin.sns.model.h6 h6VarSa2 = com.tencent.mm.plugin.sns.model.l4.Sa();
        h6VarSa2.getClass();
        SnsMethodCalculate.markStartTimeMs("isInSnsTimeline", "com.tencent.mm.plugin.sns.model.SnsPreTimelineService");
        boolean z16 = h6VarSa2.f154455c;
        SnsMethodCalculate.markEndTimeMs("isInSnsTimeline", "com.tencent.mm.plugin.sns.model.SnsPreTimelineService");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimelineUIStatusListener", "set isInSnsTimeline:%b", Boolean.valueOf(z16));
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListener");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListener");
        return false;
    }
}
