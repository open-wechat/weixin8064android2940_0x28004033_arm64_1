package wm4;

import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.WeDeviceScoreReportInfoStruct;
import com.tencent.mm.xeffect.WeDeviceScore;

/* loaded from: classes6.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p2 f393887d = new p2();

    public p2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_wevision_run_score, false);
        v2 v2Var = v2.f393946d;
        com.tencent.mm.sdk.platformtools.r4 r4VarFa = v2Var.fa();
        p3 p3Var = p3.f393888a;
        boolean z16 = r4VarFa.getBoolean("local_run_score", true);
        boolean z17 = v2Var.fa().getBoolean("need_run_score", false);
        if (zNa && z17 && z16) {
            v2Var.fa().C("local_run_score", false);
            String str = v2.f393947e;
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkLocalRunScore: start", null);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z18 = com.tencent.mm.sdk.platformtools.z.f182626k;
            double dBenchDNNCPU = WeDeviceScore.BenchDNNCPU();
            double dBenchDNNOCL = WeDeviceScore.BenchDNNOCL();
            v2Var.fa().w("local_cpu_score", (float) dBenchDNNCPU);
            v2Var.fa().w("lcoal_gpu_score", (float) dBenchDNNOCL);
            WeDeviceScoreReportInfoStruct weDeviceScoreReportInfoStruct = new WeDeviceScoreReportInfoStruct();
            weDeviceScoreReportInfoStruct.f59998d = (int) (dBenchDNNCPU * 100.0d);
            weDeviceScoreReportInfoStruct.f59999e = (int) (dBenchDNNOCL * 100.0d);
            weDeviceScoreReportInfoStruct.f60002h = weDeviceScoreReportInfoStruct.b("NeedBenchScore", z17 ? "YES" : "NO", true);
            if (z18) {
                weDeviceScoreReportInfoStruct.f60000f = 64;
            } else {
                weDeviceScoreReportInfoStruct.f60000f = 32;
            }
            weDeviceScoreReportInfoStruct.f60003i = SystemClock.elapsedRealtime() - jElapsedRealtime;
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkLocalRunScore: " + weDeviceScoreReportInfoStruct.n(), null);
            weDeviceScoreReportInfoStruct.k();
        }
        return oh5.f0.f319900a;
    }
}
