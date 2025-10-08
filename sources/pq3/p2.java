package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

@cv4.b
/* loaded from: classes4.dex */
public class p2 extends bv4.w implements cw3.a0 {
    public String aa() {
        SnsMethodCalculate.markStartTimeMs("getAccSnsPath", "com.tencent.mm.plugin.sns.PluginSns");
        String str = rg0.j1.u().e() + "sns/";
        SnsMethodCalculate.markEndTimeMs("getAccSnsPath", "com.tencent.mm.plugin.sns.PluginSns");
        return str;
    }

    public String da() {
        SnsMethodCalculate.markStartTimeMs("getAccSnsTmpPath", "com.tencent.mm.plugin.sns.PluginSns");
        String str = rg0.j1.u().e() + "sns/temp/";
        SnsMethodCalculate.markEndTimeMs("getAccSnsTmpPath", "com.tencent.mm.plugin.sns.PluginSns");
        return str;
    }
}
