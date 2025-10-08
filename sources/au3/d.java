package au3;

import com.tencent.mm.autogen.events.SnsAdCommonEvent;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f9317a;

    public d(n nVar) {
        this.f9317a = nVar;
    }

    @Override // au3.k
    public void a(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("onUIStateChange", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        n nVar = this.f9317a;
        k kVar = nVar.f9342j;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        if (kVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            k kVar2 = nVar.f9342j;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            kVar2.a(adClickActionInfo);
        }
        if (adClickActionInfo != null && adClickActionInfo.f152821b == 2) {
            SnsMethodCalculate.markStartTimeMs("publishEvent", "com.tencent.mm.plugin.sns.ad.improve.helper.AdCommonEventUtil");
            SnsAdCommonEvent snsAdCommonEvent = new SnsAdCommonEvent();
            snsAdCommonEvent.f52129g.f214409b = 3;
            snsAdCommonEvent.e();
            SnsMethodCalculate.markEndTimeMs("publishEvent", "com.tencent.mm.plugin.sns.ad.improve.helper.AdCommonEventUtil");
        }
        SnsMethodCalculate.markEndTimeMs("onUIStateChange", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$1");
    }
}
