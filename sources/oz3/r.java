package oz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import vn.w0;
import wk5.i0;

/* loaded from: classes4.dex */
public final class r implements Runnable {

    /* renamed from: d */
    public static final r f323520d = new r();

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport$1");
        Map mapE = w0.e();
        s sVar = s.f323521a;
        String str = (String) ((HashMap) mapE).get("hardware");
        String strR = str != null ? i0.r(str, ",", ";", false) : "";
        SnsMethodCalculate.markStartTimeMs("access$setCpuName$p", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        s.f323523c = strR;
        SnsMethodCalculate.markEndTimeMs("access$setCpuName$p", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        StringBuilder sb6 = new StringBuilder("get cpu name:");
        s sVar2 = s.f323521a;
        SnsMethodCalculate.markStartTimeMs("getCpuName", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        String str2 = s.f323523c;
        SnsMethodCalculate.markEndTimeMs("getCpuName", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        sb6.append(str2);
        m2.j("MicroMsg.SnsMethodReport", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport$1");
    }
}
