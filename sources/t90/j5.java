package t90;

import com.tencent.mm.autogen.events.ResendSnsByUpdateXmlEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import dl.vr;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class j5 extends com.tencent.mm.sdk.event.n {
    public j5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListener");
        ResendSnsByUpdateXmlEvent resendSnsByUpdateXmlEvent = (ResendSnsByUpdateXmlEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListener");
        if (rg0.j1.a()) {
            vr vrVar = resendSnsByUpdateXmlEvent.f52052g;
            ArrayList arrayList = vrVar.f214397a;
            String str = vrVar.f214398b;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResendSnsByUpdateXmlListener", "ResendSnsByUpdateXmlEvent, try resend sns", null);
            com.tencent.mm.sdk.platformtools.x3.h(new i5(this, arrayList, str));
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ResendSnsByUpdateXmlListener", "ResendSnsByUpdateXmlEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListener");
        return false;
    }
}
