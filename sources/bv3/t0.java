package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class t0 {
    public static void a(r0 r0Var) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter");
        if (r0Var != null) {
            try {
                b(r0Var.getChannel(), r0Var.j());
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter");
    }

    public static void b(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter");
        try {
            pw3.l0.a(str, str2);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter");
    }
}
