package oz3;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.SnsMethodReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import rd5.t0;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f323521a = new s();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f323522b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static String f323523c = "";

    /* renamed from: d, reason: collision with root package name */
    public static int f323524d = -1;

    static {
        ((t0) t0.f344539d).g(r.f323520d);
    }

    public final void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("check", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        HashMap map = f323522b;
        if (!map.containsKey(Integer.valueOf(i16))) {
            map.put(Integer.valueOf(i16), new SnsMethodReportStruct());
        }
        SnsMethodCalculate.markEndTimeMs("check", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
    }

    public final void b(int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("fillContentCost", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        a(i16);
        SnsMethodReportStruct snsMethodReportStruct = (SnsMethodReportStruct) f323522b.get(Integer.valueOf(i16));
        if (snsMethodReportStruct != null) {
            snsMethodReportStruct.f57697g = (int) j16;
        }
        SnsMethodCalculate.markEndTimeMs("fillContentCost", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
    }

    public final void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        SnsMethodReportStruct snsMethodReportStruct = (SnsMethodReportStruct) f323522b.remove(Integer.valueOf(i16));
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_improve_method_report, false)) {
            if (snsMethodReportStruct != null) {
                snsMethodReportStruct.f57694d = snsMethodReportStruct.b("CpuInfo", f323523c, true);
            }
            if (snsMethodReportStruct != null) {
                snsMethodReportStruct.f57700j = f323524d;
            }
            if (snsMethodReportStruct != null) {
                snsMethodReportStruct.f57702l = 1;
            }
            if (snsMethodReportStruct != null) {
                snsMethodReportStruct.k();
            }
        }
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
    }

    public final void d(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsAd", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        a(i16);
        SnsMethodReportStruct snsMethodReportStruct = (SnsMethodReportStruct) f323522b.get(Integer.valueOf(i16));
        if (snsMethodReportStruct != null) {
            snsMethodReportStruct.f57701k = z16 ? 1 : 2;
        }
        SnsMethodCalculate.markEndTimeMs("setIsAd", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
    }

    public final void e(int i16, String name) {
        SnsMethodCalculate.markStartTimeMs("setName", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        kotlin.jvm.internal.o.g(name, "name");
        a(i16);
        SnsMethodReportStruct snsMethodReportStruct = (SnsMethodReportStruct) f323522b.get(Integer.valueOf(i16));
        if (snsMethodReportStruct != null) {
            snsMethodReportStruct.f57695e = snsMethodReportStruct.b("FeedType", name, true);
        }
        SnsMethodCalculate.markEndTimeMs("setName", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
    }
}
