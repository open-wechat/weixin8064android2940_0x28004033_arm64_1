package t90;

import com.tencent.mm.autogen.events.OmitAllResendSnsEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class v4 extends com.tencent.mm.sdk.event.n {
    public v4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.OmitAllResendSnsListener");
        OmitAllResendSnsEvent omitAllResendSnsEvent = (OmitAllResendSnsEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.OmitAllResendSnsListener");
        if (rg0.j1.a()) {
            ArrayList arrayList = omitAllResendSnsEvent.f51905g.f212725a;
            com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
            a2VarIc.getClass();
            SnsMethodCalculate.markStartTimeMs("omitResendSns", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            com.tencent.mm.plugin.sns.storage.k2 k2VarFa = com.tencent.mm.plugin.sns.model.l4.Fa();
            long jB = k2VarFa.b(-1L);
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    g73.a aVar = (g73.a) it.next();
                    SnsInfo snsInfoG1 = a2VarIc.G1((int) aVar.f236580a);
                    if (snsInfoG1 != null) {
                        snsInfoG1.setOmittedFailResend();
                        a2VarIc.Q4((int) aVar.f236580a, snsInfoG1);
                    }
                }
                k2VarFa.h(jB);
                SnsMethodCalculate.markEndTimeMs("omitResendSns", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.OmitAllResendSnsListener");
            } catch (Throwable th6) {
                k2VarFa.h(jB);
                SnsMethodCalculate.markEndTimeMs("omitResendSns", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                throw th6;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OmitAllResendSnsListener", "OmitAllResendSnsEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.OmitAllResendSnsListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.OmitAllResendSnsListener");
        return false;
    }
}
