package t90;

import android.os.Looper;
import com.tencent.mm.autogen.events.StatusNotifyFunctionEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public class j6 extends com.tencent.mm.sdk.event.n {
    public j6() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListener");
        StatusNotifyFunctionEvent statusNotifyFunctionEvent = (StatusNotifyFunctionEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListener");
        if (rg0.j1.a()) {
            int i16 = statusNotifyFunctionEvent.f52208g.f214507a;
            if (i16 != 9 && i16 == 7) {
                new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new i6(this, statusNotifyFunctionEvent));
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.StatusNotifyFunctionListener", "StatusNotifyFunctionEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListener");
        return false;
    }
}
