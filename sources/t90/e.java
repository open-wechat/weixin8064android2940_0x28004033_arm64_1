package t90;

import com.tencent.mm.autogen.events.ChattingUIStatusEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public class e extends com.tencent.mm.sdk.event.n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.ChattingUIStatusListener");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.ChattingUIStatusListener");
        com.tencent.mm.plugin.sns.model.h6 h6VarSa = com.tencent.mm.plugin.sns.model.l4.Sa();
        boolean z16 = ((ChattingUIStatusEvent) iEvent).f51392g.f213378a;
        h6VarSa.getClass();
        SnsMethodCalculate.markStartTimeMs("setIsInChatting", "com.tencent.mm.plugin.sns.model.SnsPreTimelineService");
        h6VarSa.f154454b = z16;
        SnsMethodCalculate.markEndTimeMs("setIsInChatting", "com.tencent.mm.plugin.sns.model.SnsPreTimelineService");
        com.tencent.mm.plugin.sns.model.h6 h6VarSa2 = com.tencent.mm.plugin.sns.model.l4.Sa();
        h6VarSa2.getClass();
        SnsMethodCalculate.markStartTimeMs("isInChatting", "com.tencent.mm.plugin.sns.model.SnsPreTimelineService");
        boolean z17 = h6VarSa2.f154454b;
        SnsMethodCalculate.markEndTimeMs("isInChatting", "com.tencent.mm.plugin.sns.model.SnsPreTimelineService");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIStatusListener", "set isInChatting:%b", Boolean.valueOf(z17));
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ChattingUIStatusListener");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ChattingUIStatusListener");
        return false;
    }
}
