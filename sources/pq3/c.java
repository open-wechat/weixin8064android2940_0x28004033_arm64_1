package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

@cv4.b
/* loaded from: classes.dex */
public class c extends bv4.w implements cw3.y {
    public void aa(int i16, String str, int i17) {
        SnsMethodCalculate.markStartTimeMs("doNetSceneAdDataReport", "com.tencent.mm.plugin.sns.AdDataReportService");
        com.tencent.mm.modelstat.u uVar = new com.tencent.mm.modelstat.u(i16, str, i17);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(uVar);
        SnsMethodCalculate.markEndTimeMs("doNetSceneAdDataReport", "com.tencent.mm.plugin.sns.AdDataReportService");
    }
}
