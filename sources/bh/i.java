package bh;

import android.content.Context;
import android.os.health.HealthStats;
import android.os.health.SystemHealthManager;
import dh.n1;
import java.util.Iterator;
import java.util.List;
import vi.j;
import yg.f1;
import yg.x2;
import yg.y2;

/* loaded from: classes11.dex */
public abstract class i {
    public static double a(n1 n1Var, HealthStats healthStats) {
        return ((n1Var.e("modem.controller.idle") / 3600000.0d) * n(healthStats, 10024)) + 0.0d + ((n1Var.e("modem.controller.rx") / 3600000.0d) * n(healthStats, 10025)) + ((n1Var.e("modem.controller.tx") / 3600000.0d) * n(healthStats, 10026));
    }

    public static double b(n1 n1Var, HealthStats healthStats, double d16, double d17) {
        double dE = n1Var.e("radio.active");
        if (dE <= 0.0d) {
            double dA = n1Var.a("modem.controller.rx") + 0.0d;
            int iH = n1Var.h("modem.controller.tx");
            for (int i16 = 0; i16 < iH; i16++) {
                dA += n1Var.b("modem.controller.tx", i16);
            }
            dE = dA / (iH + 1);
        }
        return 0.0d + ((((dE / 3600.0d) / (((d16 + d17) / 8.0d) / 2048.0d)) / 3600.0d) * (n(healthStats, 10054) + n(healthStats, 10055)));
    }

    public static double c(n1 n1Var, HealthStats healthStats) {
        long jO = o(healthStats, 10061) / 1000;
        double dE = n1Var.e("radio.active");
        if (dE <= 0.0d) {
            double dA = n1Var.a("modem.controller.rx") + 0.0d;
            int iH = n1Var.h("modem.controller.tx");
            for (int i16 = 0; i16 < iH; i16++) {
                dA += n1Var.b("modem.controller.tx", i16);
            }
            dE = dA / (iH + 1);
        }
        return (dE / 3600000.0d) * jO;
    }

    public static double d(n1 n1Var, HealthStats healthStats) {
        return ((n1Var.e("wifi.controller.idle") / 3600000.0d) * n(healthStats, 10016)) + 0.0d + ((n1Var.e("wifi.controller.rx") / 3600000.0d) * n(healthStats, 10017)) + ((n1Var.e("wifi.controller.tx") / 3600000.0d) * n(healthStats, 10018));
    }

    public static double e(n1 n1Var, HealthStats healthStats, double d16, double d17) {
        if (d16 < 0.0d || d17 < 0.0d) {
            return 0.0d;
        }
        if (d16 == 0.0d && d17 == 0.0d) {
            return 0.0d;
        }
        return 0.0d + (((n1Var.e("wifi.active") / 3600.0d) / (((d16 + d17) / 8.0d) / 2048.0d)) * (n(healthStats, 10056) + n(healthStats, 10057))) + ((n1Var.e("wifi.on") / 3600000.0d) * n(healthStats, 10028)) + ((n1Var.e("wifi.scan") / 3600000.0d) * o(healthStats, 10030));
    }

    public static double f(n1 n1Var, long j16) {
        return (n1Var.e("cpu.active") / 3600000.0d) * j16;
    }

    public static double g(n1 n1Var, f1 f1Var, long j16, boolean z16) {
        Iterator it = f1Var.f436376e.iterator();
        boolean z17 = false;
        while (it.hasNext()) {
            Iterator it5 = ((y2) it.next()).f436550a.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((Long) ((x2) it5.next()).f436542a).longValue() > 0) {
                    z17 = true;
                    break;
                }
            }
        }
        if (z17) {
            return i(n1Var, f1Var, j16, z16);
        }
        j.c("HealthStatsHelper", "estimate CPU by device stats", new Object[0]);
        return h(n1Var, f1Var, j16);
    }

    public static double h(n1 n1Var, f1 f1Var, long j16) {
        long j17 = 0;
        double dC = 0.0d;
        if (j16 > 0) {
            long jLongValue = 0;
            for (int i16 = 0; i16 < f1Var.f436375d.size(); i16++) {
                Iterator it = ((y2) f1Var.f436375d.get(i16)).f436550a.iterator();
                while (it.hasNext()) {
                    jLongValue += ((Long) ((x2) it.next()).f436542a).longValue();
                }
            }
            int i17 = 0;
            while (i17 < f1Var.f436375d.size()) {
                List list = ((y2) f1Var.f436375d.get(i17)).f436550a;
                long jLongValue2 = j17;
                for (int i18 = 0; i18 < list.size(); i18++) {
                    jLongValue2 += ((Long) ((x2) list.get(i18)).f436542a).longValue();
                }
                long j18 = (long) (((jLongValue2 * 1.0f) / jLongValue) * j16);
                int iF = n1Var.f(i17);
                if (iF >= 0 && iF < n1Var.f211415a.length) {
                    dC += (n1Var.c(iF) / 3600000.0d) * j18;
                }
                i17++;
                j17 = 0;
            }
        }
        return dC;
    }

    public static double i(n1 n1Var, f1 f1Var, long j16, boolean z16) {
        double dC = 0.0d;
        if (j16 > 0) {
            long jLongValue = 0;
            int i16 = 0;
            while (true) {
                if (i16 >= f1Var.f436376e.size()) {
                    break;
                }
                List list = ((y2) f1Var.f436376e.get(i16)).f436550a;
                int i17 = z16 ? n1Var.f211415a[i16].f211402d : 1;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jLongValue += ((Long) ((x2) it.next()).f436542a).longValue() * i17;
                }
                i16++;
            }
            for (int i18 = 0; i18 < f1Var.f436376e.size(); i18++) {
                int i19 = z16 ? n1Var.f211415a[i18].f211402d : 1;
                int i26 = 0;
                long jLongValue2 = 0;
                for (List list2 = ((y2) f1Var.f436376e.get(i18)).f436550a; i26 < list2.size(); list2 = list2) {
                    jLongValue2 += ((Long) ((x2) list2.get(i26)).f436542a).longValue() * i19;
                    i26++;
                }
                dC += (n1Var.c(i18) / 3600000.0d) * ((long) (((jLongValue2 * 1.0f) / jLongValue) * j16));
            }
        }
        return dC;
    }

    public static double j(n1 n1Var, f1 f1Var, long j16, boolean z16) {
        Iterator it = f1Var.f436376e.iterator();
        boolean z17 = false;
        while (it.hasNext()) {
            Iterator it5 = ((y2) it.next()).f436550a.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((Long) ((x2) it5.next()).f436542a).longValue() > 0) {
                    z17 = true;
                    break;
                }
            }
        }
        if (z17) {
            return l(n1Var, f1Var, j16, z16);
        }
        j.c("HealthStatsHelper", "estimate CPU by device stats", new Object[0]);
        return k(n1Var, f1Var, j16);
    }

    public static double k(n1 n1Var, f1 f1Var, long j16) {
        long jLongValue = 0;
        double d16 = 0.0d;
        if (j16 > 0) {
            for (int i16 = 0; i16 < f1Var.f436375d.size(); i16++) {
                Iterator it = ((y2) f1Var.f436375d.get(i16)).f436550a.iterator();
                while (it.hasNext()) {
                    jLongValue += ((Long) ((x2) it.next()).f436542a).longValue();
                }
            }
            for (int i17 = 0; i17 < f1Var.f436375d.size(); i17++) {
                List list = ((y2) f1Var.f436375d.get(i17)).f436550a;
                for (int i18 = 0; i18 < list.size(); i18++) {
                    long jLongValue2 = (long) (((((Long) ((x2) list.get(i18)).f436542a).longValue() * 1.0f) / jLongValue) * j16);
                    int iF = n1Var.f(i17);
                    if (iF >= 0 && iF < n1Var.f211415a.length) {
                        d16 += (n1Var.d(iF, i18) / 3600000.0d) * jLongValue2;
                    }
                }
            }
        }
        return d16;
    }

    public static double l(n1 n1Var, f1 f1Var, long j16, boolean z16) {
        long jLongValue = 0;
        double d16 = 0.0d;
        if (j16 > 0) {
            int i16 = 0;
            while (true) {
                if (i16 >= f1Var.f436376e.size()) {
                    break;
                }
                List list = ((y2) f1Var.f436376e.get(i16)).f436550a;
                int i17 = z16 ? n1Var.f211415a[i16].f211402d : 1;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jLongValue += ((Long) ((x2) it.next()).f436542a).longValue() * i17;
                }
                i16++;
            }
            for (int i18 = 0; i18 < f1Var.f436376e.size(); i18++) {
                List list2 = ((y2) f1Var.f436376e.get(i18)).f436550a;
                int i19 = z16 ? n1Var.f211415a[i18].f211402d : 1;
                for (int i26 = 0; i26 < list2.size(); i26++) {
                    d16 += (n1Var.d(i18, i26) / 3600000.0d) * ((long) ((((((Long) ((x2) list2.get(i26)).f436542a).longValue() * i19) * 1.0f) / jLongValue) * j16));
                }
            }
        }
        return d16;
    }

    public static HealthStats m(Context context) {
        try {
            return ((SystemHealthManager) context.getSystemService("systemhealth")).takeMyUidSnapshot();
        } catch (Exception e16) {
            j.f("HealthStatsHelper", "takeMyUidSnapshot err: " + e16, new Object[0]);
            return null;
        }
    }

    public static long n(HealthStats healthStats, int i16) {
        if (healthStats.hasMeasurement(i16)) {
            return healthStats.getMeasurement(i16);
        }
        return 0L;
    }

    public static long o(HealthStats healthStats, int i16) {
        if (healthStats.hasTimer(i16)) {
            return healthStats.getTimerTime(i16);
        }
        return 0L;
    }

    public static double p(double d16, int i16) {
        return Math.round(d16 * r0) / Math.pow(10.0d, i16);
    }
}
