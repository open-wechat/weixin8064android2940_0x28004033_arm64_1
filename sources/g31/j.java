package g31;

import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.report.quality.n1;
import com.tencent.mm.plugin.appbrand.report.quality.r1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f235349a;

    /* renamed from: b, reason: collision with root package name */
    public final int f235350b;

    /* renamed from: c, reason: collision with root package name */
    public final int f235351c;

    /* renamed from: d, reason: collision with root package name */
    public int f235352d;

    /* renamed from: e, reason: collision with root package name */
    public int f235353e;

    /* renamed from: f, reason: collision with root package name */
    public final r1 f235354f;

    public j(QualitySessionRuntime qualitySessionRuntime, r1 r1Var) {
        this.f235349a = qualitySessionRuntime.f83043e;
        this.f235351c = qualitySessionRuntime.f83044f;
        this.f235350b = qualitySessionRuntime.f83047i;
        this.f235354f = r1Var;
    }

    public void a(boolean z16) {
        r1 r1Var = this.f235354f;
        if (r1Var == null) {
            return;
        }
        n1 n1Var = r1Var.f83233c;
        if (n1Var != null) {
            this.f235352d = n1Var.ordinal();
        } else {
            this.f235352d = 0;
        }
        this.f235353e = r1Var.f83242l;
        int i16 = this.f235351c;
        int i17 = this.f235350b;
        if (z16) {
            if (r1Var != null) {
                int i18 = r1Var.f83241k;
                g0 g0Var = g0.INSTANCE;
                String str = this.f235349a;
                Integer numValueOf = Integer.valueOf(i17);
                Integer numValueOf2 = Integer.valueOf(i16);
                Integer numValueOf3 = Integer.valueOf(this.f235352d);
                int i19 = r1Var.f83243m;
                g0Var.c(14959, str, numValueOf, numValueOf2, numValueOf3, 2, Integer.valueOf(i19), Integer.valueOf(i18), Integer.valueOf(this.f235353e));
                m2.j("MicroMsg.Kv_14959", "Kv_14959.reportCpu cpu = [%d] duration = [%d] runtimeCount = [%d] canvasType = [%d]", Integer.valueOf(i19), Integer.valueOf(i18), Integer.valueOf(this.f235353e), Integer.valueOf(this.f235352d));
            }
            if (r1Var != null) {
                int i26 = r1Var.f83241k;
                int i27 = r1Var.f83239i;
                int i28 = r1Var.f83240j;
                g0 g0Var2 = g0.INSTANCE;
                g0Var2.c(14959, this.f235349a, Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(this.f235352d), 3, Integer.valueOf(i27), Integer.valueOf(i26), Integer.valueOf(this.f235353e));
                String str2 = this.f235349a;
                Integer numValueOf4 = Integer.valueOf(i17);
                Integer numValueOf5 = Integer.valueOf(i16);
                Integer numValueOf6 = Integer.valueOf(this.f235352d);
                int i29 = r1Var.f83237g;
                g0Var2.c(14959, str2, numValueOf4, numValueOf5, numValueOf6, 101, Integer.valueOf(i29), Integer.valueOf(i26), Integer.valueOf(this.f235353e));
                String str3 = this.f235349a;
                Integer numValueOf7 = Integer.valueOf(i17);
                Integer numValueOf8 = Integer.valueOf(i16);
                Integer numValueOf9 = Integer.valueOf(this.f235352d);
                int i36 = r1Var.f83238h;
                g0Var2.c(14959, str3, numValueOf7, numValueOf8, numValueOf9, 102, Integer.valueOf(i36), Integer.valueOf(i26), Integer.valueOf(this.f235353e));
                g0Var2.c(14959, this.f235349a, Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(this.f235352d), 104, Integer.valueOf(i28), Integer.valueOf(i26), Integer.valueOf(this.f235353e));
                m2.j("MicroMsg.Kv_14959", "Kv_14959.reportMemory pid = [%d] native = [%d] dalvik = [%d] delta = [%d] duration = [%d] runtimeCount = [%d] canvasType = [%d]", Integer.valueOf(i27), Integer.valueOf(i29), Integer.valueOf(i36), Integer.valueOf(i28), Integer.valueOf(i26), Integer.valueOf(this.f235353e), Integer.valueOf(this.f235352d));
            }
        }
        if (r1Var == null) {
            return;
        }
        int i37 = r1Var.f83241k;
        int i38 = r1Var.f83231a;
        g0 g0Var3 = g0.INSTANCE;
        g0Var3.c(14959, this.f235349a, Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(this.f235352d), 1, Integer.valueOf(i38), Integer.valueOf(i37), Integer.valueOf(this.f235353e));
        m2.j("MicroMsg.Kv_14959", "Kv_14959.reportFps fps = [%d] duration = [%d] runtimeCount = [%d] canvasType = [%d]", Integer.valueOf(i38), Integer.valueOf(i37), Integer.valueOf(this.f235353e), Integer.valueOf(this.f235352d));
        int i39 = (int) r1Var.f83232b;
        if (i39 == -1) {
            m2.e("MicroMsg.Kv_14959", "variance == -1!", null);
        } else {
            g0Var3.c(14959, this.f235349a, Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(this.f235352d), 105, Integer.valueOf(i39), Integer.valueOf(i37), Integer.valueOf(this.f235353e));
            m2.j("MicroMsg.Kv_14959", "Kv_14959.reportFps variance fps = [%d] eventid: [%d] duration = [%d] runtimeCount = [%d] canvasType = [%d]", Integer.valueOf(i39), 105, Integer.valueOf(i37), Integer.valueOf(this.f235353e), Integer.valueOf(this.f235352d));
        }
    }
}
