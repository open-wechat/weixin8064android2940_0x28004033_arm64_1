package xw1;

import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import kw1.i;
import oy1.e;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a */
    public static Boolean f427955a = null;

    /* renamed from: b */
    public static String f427956b = "";

    public static boolean a() {
        if (f427955a == null) {
            if (i.g()) {
                f427955a = Boolean.TRUE;
            } else {
                f427955a = Boolean.valueOf(((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_edge_computing_is_monitor_performance, false));
            }
            m2.j("EdgeComputingMonitor", "[EdgeComputingMonitor] getMonitorPerformanceSwitch sMonitorSwitch : " + f427955a, null);
        }
        return f427955a.booleanValue();
    }

    public static void b(String str, int i16, long j16) {
        if (a()) {
            g0.INSTANCE.c(20177, str, Integer.valueOf(i16), Long.valueOf(j16));
        }
        i.b("EdgeComputingMonitor", "[EdgeComputingMonitor] monitorProcess configID : %s, process : %d, reportTimeEC : %d", str, Integer.valueOf(i16), Long.valueOf(j16));
    }

    public static void c(long j16, int i16) {
        if (j16 <= 10) {
            g0.INSTANCE.idkeyStat(1409L, 26L, 1L, false);
        } else if (j16 <= 100) {
            g0.INSTANCE.idkeyStat(1409L, 27L, 1L, false);
        } else if (j16 <= 1000) {
            g0.INSTANCE.idkeyStat(1409L, 28L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(1409L, 29L, 1L, false);
        }
        if (j16 <= 1000) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(1409L, 53L, j16, false);
            g0Var.idkeyStat(1409L, 54L, 1L, false);
        }
        g0 g0Var2 = g0.INSTANCE;
        g0Var2.idkeyStat(1409L, 98L, 1L, false);
        if (a()) {
            g0Var2.c(20176, f427956b, 5, Long.valueOf(j16), Integer.valueOf(i16), "");
        }
        i.b("EdgeComputingMonitor", "[EdgeComputingMonitor] statJsApiCostTime configID : %s, costTime : %d, type : %d", f427956b, Long.valueOf(j16), Integer.valueOf(i16));
    }

    public static void d(int i16) {
        if (i16 == 1) {
            g0.INSTANCE.idkeyStat(1409L, 38L, 1L, false);
        } else if (i16 == 2) {
            g0.INSTANCE.idkeyStat(1409L, 30L, 1L, false);
        } else if (i16 == 3) {
            g0.INSTANCE.idkeyStat(1409L, 31L, 1L, false);
        } else if (i16 == 4) {
            g0.INSTANCE.idkeyStat(1409L, 32L, 1L, false);
        } else if (i16 != 5) {
            return;
        } else {
            g0.INSTANCE.idkeyStat(1409L, 33L, 1L, false);
        }
        i.a("EdgeComputingMonitor", "[EdgeComputingMonitor] statRealReportProcess reportProcess : " + i16);
    }

    public static void e(String str, long j16) {
        if (a()) {
            g0.INSTANCE.c(20176, str, 11, 0, Long.valueOf(j16), "");
        }
    }

    public static void f(boolean z16) {
        if (z16) {
            g0.INSTANCE.idkeyStat(1409L, 20L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(1409L, 21L, 1L, false);
        }
        g0.INSTANCE.idkeyStat(1409L, 55L, 1L, false);
        i.a("EdgeComputingMonitor", "[EdgeComputingMonitor] statScriptConfigParseError success : " + z16);
    }

    public static void g(boolean z16) {
        if (z16) {
            g0.INSTANCE.idkeyStat(1409L, 177L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(1409L, 178L, 1L, false);
        }
        g0.INSTANCE.idkeyStat(1409L, 179L, 1L, false);
        i.a("EdgeComputingMonitor", "[EdgeComputingMonitor] statScriptDownloadSuccess success : " + z16);
    }

    public static void h(boolean z16) {
        if (z16) {
            g0.INSTANCE.idkeyStat(1409L, 24L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(1409L, 25L, 1L, false);
        }
        g0.INSTANCE.idkeyStat(1409L, 37L, 1L, false);
        i.a("EdgeComputingMonitor", "[EdgeComputingMonitor] statV8ScriptEngineInitError success : " + z16);
    }

    public static void i(boolean z16) {
        if (z16) {
            g0.INSTANCE.idkeyStat(1409L, 22L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(1409L, 23L, 1L, false);
        }
        g0.INSTANCE.idkeyStat(1409L, 36L, 1L, false);
        i.a("EdgeComputingMonitor", "[EdgeComputingMonitor] statSqlConfigParseError success : " + z16);
    }

    public static void j(String str, long j16, int i16) {
        if (j16 <= 10) {
            g0.INSTANCE.idkeyStat(1409L, 8L, 1L, false);
        } else if (j16 <= 100) {
            g0.INSTANCE.idkeyStat(1409L, 9L, 1L, false);
        } else if (j16 <= 1000) {
            g0.INSTANCE.idkeyStat(1409L, 10L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(1409L, 11L, 1L, false);
        }
        if (j16 <= 1000) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(1409L, 45L, j16, false);
            g0Var.idkeyStat(1409L, 46L, 1L, false);
        }
        g0 g0Var2 = g0.INSTANCE;
        g0Var2.idkeyStat(1409L, 91L, 1L, false);
        if (a()) {
            g0Var2.c(20176, str, 2, Long.valueOf(j16), Integer.valueOf(i16), "");
        }
        i.b("EdgeComputingMonitor", "[EdgeComputingMonitor] statStorageCostTime configID : %s, costTime : %d, dataSzie : %d", str, Long.valueOf(j16), Integer.valueOf(i16));
    }
}
