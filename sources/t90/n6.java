package t90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public class n6 extends com.tencent.mm.sdk.event.n {
    public n6() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.TrigerAdReportListener");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.TrigerAdReportListener");
        if (rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TrigerAdReportListener", "triger snslogmgr try report", null);
            com.tencent.mm.plugin.sns.model.l4.lc().p();
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.TrigerAdReportListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TrigerAdReportListener", "TrigerAdReportEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.TrigerAdReportListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.TrigerAdReportListener");
        return false;
    }
}
