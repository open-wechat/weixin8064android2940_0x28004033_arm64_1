package s90;

import com.tencent.mm.app.q2;
import com.tencent.mm.autogen.events.RemoveSnsTaskEvent;
import com.tencent.mm.autogen.events.TrigerAdReportEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import rg0.j1;

/* loaded from: classes4.dex */
public class y extends q2 {
    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        SnsMethodCalculate.markStartTimeMs("onAppBackground", "com.tencent.mm.feature.sns.extension.SnsAppForegroundListener");
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (!rg0.m.s()) {
                RemoveSnsTaskEvent removeSnsTaskEvent = new RemoveSnsTaskEvent();
                removeSnsTaskEvent.f52025g.f214286a = 0;
                removeSnsTaskEvent.e();
                new TrigerAdReportEvent().e();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onAppBackground", "com.tencent.mm.feature.sns.extension.SnsAppForegroundListener");
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        SnsMethodCalculate.markStartTimeMs("onAppForeground", "com.tencent.mm.feature.sns.extension.SnsAppForegroundListener");
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (!rg0.m.s()) {
                RemoveSnsTaskEvent removeSnsTaskEvent = new RemoveSnsTaskEvent();
                removeSnsTaskEvent.f52025g.f214286a = 1;
                removeSnsTaskEvent.e();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onAppForeground", "com.tencent.mm.feature.sns.extension.SnsAppForegroundListener");
    }
}
