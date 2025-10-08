package t90;

import com.tencent.mm.autogen.events.GetAllNeedResendSnsEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import dl.ef;

/* loaded from: classes4.dex */
public class p4 extends com.tencent.mm.sdk.event.n {
    public p4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.GetAllNeedResendSnsListener");
        GetAllNeedResendSnsEvent getAllNeedResendSnsEvent = (GetAllNeedResendSnsEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.GetAllNeedResendSnsListener");
        if (rg0.j1.a()) {
            ef efVar = getAllNeedResendSnsEvent.f51723g;
            com.tencent.mm.plugin.sns.model.l4.ic().v1();
            efVar.getClass();
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.GetAllNeedResendSnsListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetAllNeedResendSnsListener", "GetAllNeedResendSnsEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.GetAllNeedResendSnsListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.GetAllNeedResendSnsListener");
        return false;
    }
}
