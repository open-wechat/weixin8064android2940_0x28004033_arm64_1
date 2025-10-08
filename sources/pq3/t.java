package pq3;

import com.tencent.mm.autogen.events.ExtStartSnsServerAndCallbackOnFpSetSizeEvent;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import dl.u8;

/* loaded from: classes14.dex */
public class t extends com.tencent.mm.sdk.event.n {
    public t() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener");
        ExtStartSnsServerAndCallbackOnFpSetSizeEvent extStartSnsServerAndCallbackOnFpSetSizeEvent = (ExtStartSnsServerAndCallbackOnFpSetSizeEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener");
        boolean z16 = false;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener", "ExtStartSnsServerAndCallbackOnFpSetSizeEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener");
        } else if (extStartSnsServerAndCallbackOnFpSetSizeEvent instanceof ExtStartSnsServerAndCallbackOnFpSetSizeEvent) {
            d6 d6VarJc = com.tencent.mm.plugin.sns.model.l4.Jc();
            u8 u8Var = extStartSnsServerAndCallbackOnFpSetSizeEvent.f51558g;
            d6VarJc.w(u8Var.f214213a, u8Var.f214214b, new s(this, extStartSnsServerAndCallbackOnFpSetSizeEvent));
            u8 u8Var2 = extStartSnsServerAndCallbackOnFpSetSizeEvent.f51558g;
            d6VarJc.e(1, u8Var2.f214214b, u8Var2.f214215c, u8Var2.f214216d, 0);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener");
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener", "mismatched event", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener");
        return z16;
    }
}
