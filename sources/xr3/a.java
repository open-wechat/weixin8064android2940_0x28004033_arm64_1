package xr3;

import com.tencent.mm.autogen.events.SnsAdCommonEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.vu;

/* loaded from: classes4.dex */
public abstract class a {
    public static final void a(int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("publishEvent", "com.tencent.mm.plugin.sns.ad.improve.helper.AdCommonEventUtil");
        SnsAdCommonEvent snsAdCommonEvent = new SnsAdCommonEvent();
        vu vuVar = snsAdCommonEvent.f52129g;
        vuVar.f214409b = i16;
        vuVar.getClass();
        vuVar.f214408a = j16;
        vuVar.getClass();
        vuVar.getClass();
        vuVar.getClass();
        snsAdCommonEvent.e();
        SnsMethodCalculate.markEndTimeMs("publishEvent", "com.tencent.mm.plugin.sns.ad.improve.helper.AdCommonEventUtil");
    }
}
