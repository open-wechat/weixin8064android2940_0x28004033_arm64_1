package e04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import vn.w0;
import wk5.i0;

/* loaded from: classes4.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public static final a f217658d = new a();

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport$1");
        Map mapE = w0.e();
        b bVar = b.f217659a;
        String str = (String) ((HashMap) mapE).get("hardware");
        String strR = str != null ? i0.r(str, ",", ";", false) : "";
        SnsMethodCalculate.markStartTimeMs("access$setCpuName$p", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
        b.f217661c = strR;
        SnsMethodCalculate.markEndTimeMs("access$setCpuName$p", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
        StringBuilder sb6 = new StringBuilder("get cpu name:");
        b bVar2 = b.f217659a;
        SnsMethodCalculate.markStartTimeMs("getCpuName", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
        String str2 = b.f217661c;
        SnsMethodCalculate.markEndTimeMs("getCpuName", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
        sb6.append(str2);
        m2.j("MicroMsg.SnsMethodReport", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport$1");
    }
}
