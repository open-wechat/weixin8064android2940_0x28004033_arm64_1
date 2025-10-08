package xg;

import android.content.ComponentName;
import android.os.SystemClock;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import wk5.n0;
import yg.c1;
import yg.g2;
import yg.h3;
import yg.o2;
import yg.w3;
import yg.y2;

/* loaded from: classes11.dex */
public class v implements w {

    /* renamed from: d */
    public f0 f423317d;

    /* renamed from: e */
    public c1 f423318e;

    /* renamed from: f */
    public long f423319f;

    @Override // yg.i3
    public void a(h3 h3Var) {
    }

    @Override // yg.f2
    public void b(o2 o2Var) {
        c1 c1Var = new c1(this.f423317d, "internal");
        c1Var.f436320l = b.b(o2Var.f436477d);
        ((HashMap) c1Var.f436311c).put(g2.class, o2Var);
        m(c1Var);
    }

    @Override // yg.r3
    public void c(w3 w3Var, long j16) {
    }

    @Override // xg.e0
    public void d(boolean z16) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j16 = this.f423319f;
        long j17 = jUptimeMillis - j16;
        if (j16 <= 0 || j17 <= 0) {
            vi.j.f("Matrix.battery.BatteryPrinter", "skip invalid battery tracing, bgn = " + this.f423319f + ", during = " + j17, new Object[0]);
            return;
        }
        this.f423318e.l();
        b bVar = this.f423318e.f436320l;
        if (bVar != null) {
            bVar.f423251o = new AtomicBoolean(z16);
        }
        l(this.f423318e);
    }

    @Override // com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesListener
    public void e(y2 y2Var) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        int i16;
        v vVar = this;
        y2 y2Var2 = y2Var;
        u uVar = new u();
        uVar.i();
        StringBuilder sb6 = uVar.f423316a;
        sb6.append("| Thread WatchDog");
        uVar.a("\n");
        uVar.b("jiffies(" + y2Var2.f436550a.size() + ")");
        uVar.h("desc", "(status)name(tid)\ttotal");
        for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry : y2Var2.f436550a) {
            long jLongValue = ((Long) threadJiffiesEntry.f436542a).longValue();
            sb6.append("|   -> (");
            sb6.append(threadJiffiesEntry.f33980d ? "+" : "~");
            sb6.append("/");
            sb6.append(threadJiffiesEntry.f33981e);
            sb6.append(")");
            sb6.append(threadJiffiesEntry.f33979c);
            sb6.append("(");
            sb6.append(Integer.valueOf(threadJiffiesEntry.f33978b));
            sb6.append(")\t");
            sb6.append(Long.valueOf(jLongValue));
            sb6.append("\tjiffies");
            uVar.a("\n");
        }
        uVar.b("stacks");
        a0 a0Var = vVar.f423317d.f423264d;
        boolean z16 = a0Var.f423229s;
        if (!z16 || !a0Var.f423234x.isEmpty()) {
            for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry2 : y2Var2.f436550a) {
                for (String str : vVar.f423317d.f423264d.f423234x) {
                    if (str.equalsIgnoreCase(threadJiffiesEntry2.f33979c) || threadJiffiesEntry2.f33979c.contains(str)) {
                        z16 = true;
                        break;
                    }
                }
                if (z16) {
                    break;
                }
            }
        }
        if (z16) {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            int i17 = 0;
            vi.j.c("Matrix.battery.BatteryPrinter", "onWatchingThreads dump stacks, get all threads size = " + allStackTraces, new Object[0]);
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it5 = allStackTraces.entrySet().iterator();
            while (it5.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it5.next();
                Thread key = next.getKey();
                StackTraceElement[] value = next.getValue();
                String name = key.getName();
                Iterator it6 = y2Var2.f436550a.iterator();
                while (it6.hasNext()) {
                    String str2 = ((JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry) it6.next()).f33979c;
                    if (str2.equalsIgnoreCase(name) || name.contains(str2)) {
                        sb6.append("|   -> ");
                        sb6.append("(");
                        sb6.append(key.getState());
                        sb6.append(")");
                        sb6.append((Object) name);
                        sb6.append("(");
                        sb6.append(Long.valueOf(key.getId()));
                        sb6.append(")");
                        uVar.a("\n");
                        vVar.f423317d.f423264d.A.getClass();
                        if (value == null) {
                            it = it5;
                            i16 = i17;
                        } else {
                            ArrayList arrayList = new ArrayList(value.length);
                            int length = value.length;
                            int i18 = i17;
                            while (i18 < length) {
                                StackTraceElement stackTraceElement = value[i18];
                                String className = stackTraceElement.getClassName();
                                kotlin.jvm.internal.o.f(className, "className");
                                Iterator<Map.Entry<Thread, StackTraceElement[]>> it7 = it5;
                                if (!n0.y(className, "com.tencent.matrix", false) && !n0.y(className, "java.lang.reflect", false) && !n0.y(className, "$Proxy2", false) && !n0.y(className, "android.os", false)) {
                                    arrayList.add(stackTraceElement);
                                }
                                i18++;
                                i17 = 0;
                                it5 = it7;
                            }
                            it = it5;
                            i16 = i17;
                            StringBuilder sb7 = new StringBuilder();
                            Iterator it8 = arrayList.iterator();
                            while (it8.hasNext()) {
                                StackTraceElement stackTraceElement2 = (StackTraceElement) it8.next();
                                sb7.append((sb7.length() == 0 ? 1 : i16) != 0 ? "" : "\n");
                                sb7.append("at ");
                                sb7.append(stackTraceElement2);
                            }
                            if (sb7.length() == 0) {
                            }
                        }
                        int length2 = value.length;
                        for (int i19 = i16; i19 < length2; i19++) {
                            StackTraceElement stackTraceElement3 = value[i19];
                            sb6.append("|      ");
                            sb6.append(stackTraceElement3);
                            uVar.a("\n");
                        }
                    } else {
                        it = it5;
                        i16 = i17;
                    }
                    vVar = this;
                    i17 = i16;
                    it5 = it;
                }
                vVar = this;
                y2Var2 = y2Var;
            }
        } else {
            sb6.append("|   disabled");
            uVar.a("\n");
        }
        uVar.f();
        uVar.d();
    }

    @Override // xg.e0
    public void f() {
        this.f423319f = SystemClock.uptimeMillis();
        this.f423318e.b();
        this.f423318e.I();
    }

    @Override // yg.r3
    public void g(int i16, w3 w3Var) {
    }

    @Override // yg.t
    public void h(boolean z16, int i16, int i17, ComponentName componentName, long j16) {
    }

    public v i(f0 f0Var) {
        this.f423317d = f0Var;
        c1 c1Var = new c1(f0Var, "canary");
        this.f423318e = c1Var;
        c1Var.G();
        return this;
    }

    public void j(c1 c1Var) {
        c1Var.u(JiffiesMonitorFeature$JiffiesSnapshot.class, new e(this, c1Var));
    }

    public t k() {
        return new t();
    }

    public void l(c1 c1Var) {
        t tVarK = k();
        u uVar = new u();
        uVar.i();
        tVarK.a(c1Var, uVar);
        uVar.f();
        uVar.d();
        j(c1Var);
        m(c1Var);
    }

    public void m(c1 c1Var) {
        c1Var.x(com.tencent.matrix.batterycanary.stats.k.class, new f(this, c1Var));
    }
}
