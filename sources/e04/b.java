package e04;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.SnsMethodReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oy1.e;
import rd5.t0;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f217659a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f217660b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static String f217661c = "";

    /* renamed from: d, reason: collision with root package name */
    public static int f217662d = -1;

    static {
        ((t0) t0.f344539d).g(a.f217658d);
    }

    public final void a(int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("createViewCost", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
        SnsMethodReportStruct snsMethodReportStruct = (SnsMethodReportStruct) f217660b.get(Integer.valueOf(i16));
        if (snsMethodReportStruct != null) {
            snsMethodReportStruct.f57696f = (int) j16;
        }
        SnsMethodCalculate.markEndTimeMs("createViewCost", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
    }

    public final void b(int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("getViewCost", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
        SnsMethodReportStruct snsMethodReportStruct = (SnsMethodReportStruct) f217660b.get(Integer.valueOf(i16));
        if (snsMethodReportStruct != null) {
            snsMethodReportStruct.f57699i = (int) j16;
        }
        SnsMethodCalculate.markEndTimeMs("getViewCost", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
    }

    public final void c(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("initReport", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
        HashMap map = f217660b;
        if (map.get(Integer.valueOf(i16)) != null) {
            m2.e("MicroMsg.SnsMethodReport", "already initReport position:" + i16 + "? ", null);
            SnsMethodCalculate.markEndTimeMs("initReport", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
            return;
        }
        map.put(Integer.valueOf(i16), new SnsMethodReportStruct());
        SnsMethodReportStruct snsMethodReportStruct = (SnsMethodReportStruct) map.get(Integer.valueOf(i16));
        if (snsMethodReportStruct != null) {
            snsMethodReportStruct.f57698h = z16 ? 1 : 0;
        }
        SnsMethodCalculate.markEndTimeMs("initReport", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
    }

    public final void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
        SnsMethodReportStruct snsMethodReportStruct = (SnsMethodReportStruct) f217660b.remove(Integer.valueOf(i16));
        if (((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_improve_method_report, false)) {
            if (snsMethodReportStruct != null) {
                snsMethodReportStruct.f57694d = snsMethodReportStruct.b("CpuInfo", f217661c, true);
            }
            if (snsMethodReportStruct != null) {
                snsMethodReportStruct.f57700j = f217662d;
            }
            if (snsMethodReportStruct != null) {
                snsMethodReportStruct.f57702l = 2;
            }
            if (snsMethodReportStruct != null) {
                snsMethodReportStruct.k();
            }
        }
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
    }

    public final void e(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsAd", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
        SnsMethodReportStruct snsMethodReportStruct = (SnsMethodReportStruct) f217660b.get(Integer.valueOf(i16));
        if (snsMethodReportStruct != null) {
            snsMethodReportStruct.f57701k = z16 ? 1 : 2;
        }
        SnsMethodCalculate.markEndTimeMs("setIsAd", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
    }

    public final void f(int i16, String name) {
        SnsMethodCalculate.markStartTimeMs("setName", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
        o.g(name, "name");
        SnsMethodReportStruct snsMethodReportStruct = (SnsMethodReportStruct) f217660b.get(Integer.valueOf(i16));
        if (snsMethodReportStruct != null) {
            snsMethodReportStruct.f57695e = snsMethodReportStruct.b("FeedType", name, true);
        }
        SnsMethodCalculate.markEndTimeMs("setName", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
    }
}
