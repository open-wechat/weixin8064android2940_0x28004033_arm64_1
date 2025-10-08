package t90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public class g extends com.tencent.mm.sdk.event.n {
    public g() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.CleanError0831EventListener");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.CleanError0831EventListener");
        com.tencent.mm.plugin.sns.storage.z1 z1VarHc = com.tencent.mm.plugin.sns.model.l4.hc();
        z1VarHc.getClass();
        SnsMethodCalculate.markStartTimeMs("cleanError", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsExtStorage", "clean Error sql %s ret  %s", "update snsExtInfo3 set md5 = '', faults = '';", Boolean.valueOf(z1VarHc.f156454e.i("snsExtInfo3", "update snsExtInfo3 set md5 = '', faults = '';")));
        SnsMethodCalculate.markEndTimeMs("cleanError", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.CleanError0831EventListener");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.CleanError0831EventListener");
        return false;
    }
}
