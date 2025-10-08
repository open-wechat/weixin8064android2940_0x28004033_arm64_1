package nh;

import android.os.Process;
import android.text.TextUtils;
import android.text.format.DateFormat;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import yg.d3;
import yg.o2;

/* loaded from: classes11.dex */
public abstract class d {

    /* renamed from: a */
    public static int f311208a = 50;

    /* renamed from: b */
    public static long f311209b = 300000;

    /* renamed from: c */
    public static long f311210c = 6000;

    /* renamed from: d */
    public static long f311211d = 120;

    /* renamed from: e */
    public static long f311212e = 120000;

    /* renamed from: f */
    public static long f311213f = 2000;

    /* renamed from: g */
    public static boolean f311214g = false;

    /* renamed from: h */
    public static long f311215h = 2;

    /* renamed from: i */
    public static int f311216i = 100;

    /* renamed from: j */
    public static int f311217j = 200;

    /* renamed from: k */
    public static int f311218k = 50;

    /* renamed from: l */
    public static long f311219l = 104857600;

    /* renamed from: m */
    public static long f311220m = 60000;

    /* renamed from: n */
    public static long f311221n = 300000;

    /* renamed from: o */
    public static boolean f311222o = false;

    /* renamed from: p */
    public static boolean f311223p = false;

    /* renamed from: q */
    public static boolean f311224q = false;

    /* renamed from: r */
    public static boolean f311225r = true;

    /* renamed from: s */
    public static boolean f311226s = true;

    /* renamed from: t */
    public static boolean f311227t = true;

    /* renamed from: u */
    public static String f311228u = "";

    /* renamed from: v */
    public static long f311229v;

    /* renamed from: w */
    public static yh.k f311230w;

    /* renamed from: x */
    public static wg.u f311231x;

    /* JADX WARN: Removed duplicated region for block: B:764:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:803:0x07e2  */
    /* JADX WARN: Removed duplicated region for block: B:806:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:813:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:816:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:818:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:820:0x082f  */
    /* JADX WARN: Removed duplicated region for block: B:822:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:824:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:826:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:828:0x084b  */
    /* JADX WARN: Removed duplicated region for block: B:830:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:832:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:834:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:847:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:850:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:862:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:864:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:868:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:870:0x090b  */
    /* JADX WARN: Removed duplicated region for block: B:873:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:876:0x091d  */
    /* JADX WARN: Removed duplicated region for block: B:879:0x0926  */
    /* JADX WARN: Removed duplicated region for block: B:882:0x093d  */
    /* JADX WARN: Removed duplicated region for block: B:886:0x0951  */
    /* JADX WARN: Removed duplicated region for block: B:892:0x0985  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x0995  */
    /* JADX WARN: Removed duplicated region for block: B:898:0x09ac  */
    /* JADX WARN: Removed duplicated region for block: B:901:0x09c9  */
    /* JADX WARN: Removed duplicated region for block: B:904:0x09dd  */
    /* JADX WARN: Removed duplicated region for block: B:907:0x09f1  */
    /* JADX WARN: Removed duplicated region for block: B:910:0x0a05  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wg.u a() {
        /*
            Method dump skipped, instructions count: 2663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nh.d.a():wg.u");
    }

    public static int b() {
        String strValueOf = String.valueOf(DateFormat.format("yyyyMMdd", System.currentTimeMillis()));
        if (TextUtils.isEmpty(strValueOf)) {
            return 0;
        }
        return r4.G().getInt("battery_tkill_count_".concat(strValueOf), 0);
    }

    public static long c() {
        return Math.max(f311209b, 10000L);
    }

    public static long d() {
        return Math.max(f311212e, 10000L);
    }

    public static wg.u e() {
        if (f311231x == null && pg.d.c()) {
            f311231x = (wg.u) pg.d.d().a(wg.u.class);
        }
        wg.u uVar = f311231x;
        if (uVar == null) {
            return uVar;
        }
        if (uVar.f423598g == 4) {
            return null;
        }
        return uVar;
    }

    public static void f() {
        boolean z16 = true;
        boolean z17 = false;
        try {
            f311225r = qy1.d.g().j("clicfg_battery_thread_inspect", "1", false, true).equals("1");
            f311227t = qy1.d.g().j("clicfg_battery_bg_poll", "1", false, true).equals("1");
            x8.O(qy1.d.g().j("clicfg_battery_cpuload_threshold", "1", false, true), 50);
            x8.O(qy1.d.g().j("clicfg_battery_cpusip_threshold", "1", false, true), 10);
            f311226s = qy1.d.g().j("clicfg_battery_fg_poll", "0", false, true).equals("1");
            f311222o = qy1.d.g().j("clicfg_battery_min_report", "0", false, true).equals("1");
            f311223p = qy1.d.g().j("clicfg_battery_dump_debug", "0", false, true).equals("1");
            String strJ = qy1.d.g().j("clicfg_battery_thread_watch", "0", false, true);
            boolean z18 = "1".equalsIgnoreCase(strJ) || nl.l.a();
            f311224q = z18;
            boolean z19 = z18 && !"2".equalsIgnoreCase(strJ);
            f311224q = z19;
            if (z19) {
                f311228u = qy1.d.g().j("clicfg_battery_thread_watch_list", "", false, true);
            } else {
                f311228u = "";
            }
            f311221n = x8.O(qy1.d.g().j("clicfg_battery_min_health_stats_window", "300000", false, true), 300000);
        } catch (Exception e16) {
            m2.n("Matrix.battery.BatteryCanaryConfigs", e16, "refreshCliCfg error", new Object[0]);
        }
        if (nl.o.c() || nl.l.a()) {
            try {
                dh.n1 n1VarJ = dh.n1.j(a3.f181960a);
                for (int i16 = 0; i16 < n1VarJ.g(); i16++) {
                    try {
                        new dh.v0(i16, n1VarJ.i(n1VarJ.f(i16))).b();
                    } catch (Throwable th6) {
                        yh.r.a("CpuSpeedReader", th6.getMessage());
                        z16 = false;
                    }
                }
                try {
                    int length = n1VarJ.f211415a.length;
                    int[] iArr = new int[length];
                    for (int i17 = 0; i17 < length; i17++) {
                        iArr[i17] = n1VarJ.i(i17);
                    }
                    new dh.w0(Process.myPid(), iArr).b();
                    z17 = z16;
                } catch (Throwable th7) {
                    yh.r.a("ProcCpuSpeedReader", th7.getMessage());
                }
            } catch (Throwable th8) {
                yh.r.a("PowerProfile", th8.getMessage());
            }
            if (z17) {
                yh.r.a("AllGreen", "");
            }
        }
    }

    public static boolean g(String str, yg.c1 c1Var) {
        xg.b bVar;
        o2 o2VarT;
        if ("canary".equals(str) && (bVar = c1Var.f436320l) != null && bVar.e() >= 120 && ((nl.l.a() || nl.o.c()) && (o2VarT = c1Var.t(JiffiesMonitorFeature$JiffiesSnapshot.class)) != null && o2VarT.b())) {
            d3 d3Var = o2VarT.f436476c;
            if (!((JiffiesMonitorFeature$JiffiesSnapshot) d3Var).f33975h.f436550a.isEmpty()) {
                String str2 = ((JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry) ((JiffiesMonitorFeature$JiffiesSnapshot) d3Var).f33975h.f436550a.get(0)).f33979c;
                if (str2.startsWith("TVKDL") || str2.startsWith("Thread-")) {
                    return true;
                }
                return Arrays.asList("DNSThread", "transThread").contains(str2);
            }
        }
        return false;
    }

    public static boolean h(int i16) {
        try {
            return qy1.d.g().j("clicfg_battery_opt_" + i16, "1", false, true).equals("1");
        } catch (Exception e16) {
            m2.n("Matrix.battery.BatteryCanaryConfigs", e16, "tryOptimize expt error, id = " + i16, new Object[0]);
            return false;
        }
    }
}
