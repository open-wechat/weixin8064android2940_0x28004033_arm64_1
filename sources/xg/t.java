package xg;

import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import dh.n1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import yg.c1;
import yg.c4;
import yg.d3;
import yg.f1;
import yg.k1;
import yg.k2;
import yg.o2;
import yg.s2;
import yg.t1;
import yg.t3;
import yg.w1;
import yg.w3;
import yg.y2;

/* loaded from: classes11.dex */
public class t {
    public void a(c1 c1Var, u uVar) {
        b bVar;
        b bVar2;
        if (c1Var.f436319k != null && (bVar2 = c1Var.f436320l) != null) {
            long j16 = bVar2.f423250n;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j17 = jCurrentTimeMillis - j16;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long hours = timeUnit.toHours(j16);
            long millis = j16 - TimeUnit.HOURS.toMillis(hours);
            long minutes = timeUnit.toMinutes(millis);
            long seconds = timeUnit.toSeconds(millis - TimeUnit.MINUTES.toMillis(minutes));
            uVar.f423316a.append((Object) "| Time Range: ");
            String strC = dh.m.c(j17, null, 2, null);
            StringBuilder sb6 = uVar.f423316a;
            sb6.append((Object) strC);
            sb6.append((Object) "\t~\t");
            sb6.append((Object) dh.m.c(jCurrentTimeMillis, null, 2, null));
            sb6.append((Object) "\t=\t");
            sb6.append(Long.valueOf(hours));
            sb6.append((Object) "h");
            sb6.append(Long.valueOf(minutes));
            sb6.append((Object) "m");
            sb6.append(Long.valueOf(seconds));
            sb6.append((Object) "s");
            sb6.append("\n");
        }
        c(c1Var, uVar);
        if (c1Var.f436319k == null || (bVar = c1Var.f436320l) == null) {
            return;
        }
        uVar.b("app_stats");
        uVar.c("stat_time");
        uVar.h("time", bVar.e() + "(min)");
        uVar.h("fg", String.valueOf(bVar.f423237a));
        uVar.h("bg", String.valueOf(bVar.f423238b));
        uVar.h("fgSrv", String.valueOf(bVar.f423239c));
        uVar.h("float", String.valueOf(bVar.f423240d));
        uVar.h("devCharging", String.valueOf(bVar.f423241e));
        uVar.h("devScreenOff", String.valueOf(bVar.f423243g));
        if (!TextUtils.isEmpty(bVar.f423245i)) {
            uVar.h("sceneTop1", bVar.f423245i + "/" + bVar.f423246j);
        }
        if (!TextUtils.isEmpty(bVar.f423247k)) {
            uVar.h("sceneTop2", bVar.f423247k + "/" + bVar.f423248l);
        }
        c1Var.x(yg.w.class, new j(this, uVar));
    }

    public boolean b(o2 o2Var, c1 c1Var, u uVar) {
        b bVar;
        f1 f1Var;
        long j16;
        if (c1Var.f436319k == null || (bVar = c1Var.f436320l) == null) {
            return false;
        }
        d3 d3Var = o2Var.f436476c;
        boolean z16 = d3Var instanceof JiffiesMonitorFeature$JiffiesSnapshot;
        d3 d3Var2 = o2Var.f436475b;
        long j17 = o2Var.f436477d;
        if (z16) {
            long jMax = Math.max(1L, j17 / 60000);
            JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot = (JiffiesMonitorFeature$JiffiesSnapshot) d3Var;
            long jE = c1Var.e(((Long) jiffiesMonitorFeature$JiffiesSnapshot.f33974g.f436542a).longValue());
            uVar.f423316a.append((Object) "| ");
            StringBuilder sb6 = uVar.f423316a;
            sb6.append((Object) "cpu=");
            sb6.append(Integer.valueOf(c1Var.s()));
            sb6.append((Object) "/");
            sb6.append(Integer.valueOf(c1Var.A()));
            uVar.e();
            uVar.e();
            sb6.append((Object) "fg=");
            int iC = bVar.c();
            Integer num = dh.m.f211403a;
            sb6.append((Object) (iC != 1 ? iC != 2 ? iC != 3 ? iC != 4 ? Platform.UNKNOWN : "float" : "fgSrv" : "bg" : "fg"));
            uVar.e();
            uVar.e();
            sb6.append((Object) "during(min)=");
            sb6.append(Long.valueOf(jMax));
            uVar.e();
            uVar.e();
            sb6.append((Object) "diff(jiffies)=");
            sb6.append(jiffiesMonitorFeature$JiffiesSnapshot.f33974g.f436542a);
            uVar.e();
            uVar.e();
            sb6.append((Object) "avg(jiffies/min)=");
            sb6.append(Long.valueOf(jE));
            sb6.append("\n");
            uVar.b("jiffies(" + jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a.size() + ")");
            uVar.h("desc", "(status)name(tid)\tavg/total");
            uVar.h("inc_thread_num", String.valueOf(jiffiesMonitorFeature$JiffiesSnapshot.f33976i.f436542a));
            uVar.h("cur_thread_num", String.valueOf(((JiffiesMonitorFeature$JiffiesSnapshot) d3Var2).f33976i.f436542a));
            long j18 = 0;
            int i16 = 0;
            while (true) {
                j16 = jMax;
                if (i16 >= jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a.size()) {
                    break;
                }
                JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry = (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry) jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a.get(i16);
                long j19 = j18;
                long jLongValue = ((Long) threadJiffiesEntry.f436542a).longValue();
                if (i16 < 8) {
                    sb6.append((Object) "|   -> (");
                    sb6.append((Object) (threadJiffiesEntry.f33980d ? "+" : "~"));
                    sb6.append((Object) "/");
                    sb6.append((Object) threadJiffiesEntry.f33981e);
                    sb6.append((Object) ")");
                    sb6.append((Object) threadJiffiesEntry.f33979c);
                    sb6.append((Object) "(");
                    sb6.append(Integer.valueOf(threadJiffiesEntry.f33978b));
                    sb6.append((Object) ")\t");
                    sb6.append(Long.valueOf(c1Var.e(jLongValue)));
                    sb6.append((Object) "/");
                    sb6.append(Long.valueOf(jLongValue));
                    sb6.append((Object) "\tjiffies");
                    uVar.a("\n");
                    j18 = j19;
                } else {
                    j18 = j19 + jLongValue;
                }
                i16++;
                jMax = j16;
            }
            long j26 = j18;
            uVar.a("|\t\t......\n");
            if (j26 > 0) {
                sb6.append((Object) "|   -> R/R)");
                sb6.append((Object) "REMAINS");
                sb6.append((Object) "(");
                sb6.append(Integer.valueOf(jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a.size() - 8));
                sb6.append((Object) ")\t");
                sb6.append(Long.valueOf(c1Var.e(j26) / j16));
                sb6.append((Object) "/");
                sb6.append(Long.valueOf(j26));
                sb6.append((Object) "\tjiffies");
                uVar.a("\n");
            }
            if (jE <= 1000 && o2Var.b()) {
                return true;
            }
            sb6.append((Object) "|  ");
            sb6.append((Object) (jE > 1000 ? " #overHeat" : ""));
            sb6.append((Object) (o2Var.b() ? "" : " #invalid"));
            uVar.a("\n");
            return true;
        }
        if (d3Var instanceof yg.k) {
            uVar.c("alarm");
            uVar.g(j17 + "(mls)\t" + (j17 / 60000) + "(min)");
            yg.k kVar = (yg.k) d3Var;
            uVar.h("inc_alarm_count", String.valueOf(kVar.f436419d.f436542a));
            uVar.h("inc_trace_count", String.valueOf(kVar.f436420e.f436542a));
            uVar.h("inc_dupli_group", String.valueOf(kVar.f436421f.f436542a));
            uVar.h("inc_dupli_count", String.valueOf(kVar.f436422g.f436542a));
        } else {
            if (d3Var instanceof t3) {
                uVar.c("wake_lock");
                uVar.g(j17 + "(mls)\t" + (j17 / 60000) + "(min)");
                t3 t3Var = (t3) d3Var;
                uVar.h("inc_lock_count", String.valueOf(t3Var.f436500e));
                uVar.h("inc_time_total", String.valueOf(t3Var.f436499d));
                List list = ((t3) d3Var2).f436501f.f436550a;
                if (list.isEmpty()) {
                    return true;
                }
                uVar.c("locking");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object obj = ((s2) it.next()).f436496a;
                    w3 w3Var = (w3) obj;
                    if (!(w3Var.f436534f >= w3Var.f436533e)) {
                        uVar.g(((w3) obj).toString());
                    }
                }
                return true;
            }
            if (d3Var instanceof yg.z) {
                uVar.c("bluetooh");
                uVar.g(j17 + "(mls)\t" + (j17 / 60000) + "(min)");
                yg.z zVar = (yg.z) d3Var;
                uVar.h("inc_regs_count", String.valueOf(zVar.f436556d.f436542a));
                uVar.h("inc_dics_count", String.valueOf(zVar.f436557e.f436542a));
                uVar.h("inc_scan_count", String.valueOf(zVar.f436558f.f436542a));
            } else if (d3Var instanceof c4) {
                uVar.c("wifi");
                uVar.g(j17 + "(mls)\t" + (j17 / 60000) + "(min)");
                c4 c4Var = (c4) d3Var;
                uVar.h("inc_scan_count", String.valueOf(c4Var.f436344d.f436542a));
                uVar.h("inc_qury_count", String.valueOf(c4Var.f436345e.f436542a));
            } else {
                if (!(d3Var instanceof k2)) {
                    if (d3Var instanceof w1) {
                        uVar.c("cpufreq");
                        uVar.g(j17 + "(mls)\t" + (j17 / 60000) + "(min)");
                        uVar.h("inc", Arrays.toString(((w1) d3Var).f436528d.f436550a.toArray()));
                        uVar.h("cur", Arrays.toString(((w1) d3Var2).f436528d.f436550a.toArray()));
                        c1Var.C(w1.class, new g(this, uVar));
                        return true;
                    }
                    if (!(d3Var instanceof f1)) {
                        if (!(d3Var instanceof t1)) {
                            return false;
                        }
                        uVar.c("batt_temp");
                        uVar.g(j17 + "(mls)\t" + (j17 / 60000) + "(min)");
                        uVar.h("inc", String.valueOf(((t1) d3Var).f436498d.f436542a));
                        uVar.h("cur", String.valueOf(((t1) d3Var2).f436498d.f436542a));
                        c1Var.C(t1.class, new i(this, uVar));
                        return true;
                    }
                    long j27 = j17 / 60000;
                    long jMax2 = Math.max(1L, j27);
                    uVar.c("dev_cpu_load");
                    uVar.g(j17 + "(mls)\t" + j27 + "(min)");
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(c1Var.v());
                    sb7.append("%");
                    uVar.h("usage", sb7.toString());
                    int i17 = 0;
                    while (true) {
                        f1Var = (f1) d3Var;
                        if (i17 >= f1Var.f436375d.size()) {
                            break;
                        }
                        uVar.h("cpu" + i17, Arrays.toString(((y2) f1Var.f436375d.get(i17)).f436550a.toArray()));
                        i17++;
                    }
                    k1 k1Var = (k1) c1Var.w(k1.class);
                    if (k1Var == null || !k1Var.y()) {
                        return true;
                    }
                    uVar.c("cpu_sip");
                    n1 n1Var = k1Var.f436425k;
                    Locale locale = Locale.US;
                    uVar.h("inc_cpu_sip", String.format(locale, "%.2f(mAh)/min", Double.valueOf(f1Var.b(n1Var) / jMax2)));
                    uVar.h("cur_cpu_sip", String.format(locale, "%.2f(mAh)", Double.valueOf(((f1) d3Var2).b(n1Var))));
                    c1Var.u(JiffiesMonitorFeature$JiffiesSnapshot.class, new h(this, o2Var, n1Var, uVar, jMax2));
                    return true;
                }
                uVar.c(oa.b.LOCATION);
                uVar.g(j17 + "(mls)\t" + (j17 / 60000) + "(min)");
                uVar.h("inc_scan_count", String.valueOf(((k2) d3Var).f436426d.f436542a));
            }
        }
        return true;
    }

    public void c(c1 c1Var, u uVar) {
        if (c1Var.f436319k == null || c1Var.f436320l == null) {
            return;
        }
        c1Var.u(JiffiesMonitorFeature$JiffiesSnapshot.class, new k(this, c1Var, uVar));
        if (c1Var.t(yg.k.class) != null || c1Var.t(t3.class) != null) {
            uVar.b("awake");
            c1Var.u(yg.k.class, new l(this, c1Var, uVar));
            c1Var.u(t3.class, new m(this, c1Var, uVar));
        }
        if (c1Var.t(yg.z.class) != null || c1Var.t(c4.class) != null || c1Var.t(k2.class) != null) {
            uVar.b("scanning");
            c1Var.u(yg.z.class, new n(this, c1Var, uVar));
            c1Var.u(c4.class, new o(this, c1Var, uVar));
            c1Var.u(k2.class, new p(this, c1Var, uVar));
        }
        if (c1Var.w(yg.w.class) == null && c1Var.t(f1.class) == null && c1Var.t(w1.class) == null && c1Var.t(t1.class) == null) {
            return;
        }
        uVar.b("dev_stats");
        c1Var.u(f1.class, new q(this, c1Var, uVar));
        c1Var.u(w1.class, new r(this, c1Var, uVar));
        c1Var.u(t1.class, new s(this, c1Var, uVar));
    }
}
