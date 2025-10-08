package nh;

import c70.t2;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot;
import com.tencent.mm.sdk.platformtools.x8;
import fl0.d3;
import fl0.k3;
import fl0.n3;
import fl0.w3;
import rg.s3;
import rg.t3;
import yg.c2;

/* loaded from: classes11.dex */
public abstract class d1 {

    /* renamed from: a, reason: collision with root package name */
    public final yg.c1 f311236a;

    public d1(xg.f0 f0Var, String str) {
        this.f311236a = new w0(f0Var, str);
        a();
    }

    public abstract void a();

    public d1 b(boolean z16, boolean z17) {
        yg.c1 c1Var = this.f311236a;
        c1Var.F(JiffiesMonitorFeature$JiffiesSnapshot.class);
        if (z16) {
            c1Var.F(JiffiesMonitorFeature$UidJiffiesSnapshot.class);
        }
        if (z17) {
            c1Var.F(yg.n1.class);
        }
        return this;
    }

    public d1 c() {
        this.f311236a.F(yg.f1.class);
        return this;
    }

    public d1 d() {
        yg.c1 c1Var = this.f311236a;
        if (c1Var instanceof w0) {
            w0 monitors = (w0) c1Var;
            ((com.tencent.mm.feature.performance.q) ((t2) bv4.n0.c(t2.class))).getClass();
            kotlin.jvm.internal.o.g(monitors, "monitors");
            String str = monitors.f436327s;
            boolean zB = kotlin.jvm.internal.o.b(str, "canary");
            xg.f0 f0Var = monitors.f436319k;
            if (zB) {
                fl0.u1 u1Var = fl0.u1.f231191a;
                if (!u1Var.e() ? false : u1Var.g().f231188a) {
                    monitors.F(fl0.k0.class);
                }
                if (w3.f231231a.b()) {
                    monitors.F(n3.class);
                }
                if (k3.f231097a.a()) {
                    monitors.F(d3.class);
                }
                if ((f0Var != null ? (y1) f0Var.i(y1.class) : null) != null) {
                    monitors.F(x1.class);
                }
                if ((f0Var != null ? (rg.k1) f0Var.i(rg.k1.class) : null) != null) {
                    monitors.F(rg.w0.class);
                    if (rg.b0.f345237f.c()) {
                        monitors.F(rg.a0.class);
                    }
                    if (rg.g.f345283f.c()) {
                        monitors.F(rg.f.class);
                    }
                    if (t3.f345403f.c()) {
                        monitors.F(s3.class);
                    }
                }
            } else if (kotlin.jvm.internal.o.b(str, "module") && kotlin.jvm.internal.o.b(monitors.z(), "Finder")) {
                fl0.u1 u1Var2 = fl0.u1.f231191a;
                if (!u1Var2.e() ? false : u1Var2.g().f231188a) {
                    monitors.F(fl0.k0.class);
                    monitors.F(fl0.j.class);
                }
                if (w3.f231231a.b()) {
                    monitors.F(n3.class);
                    monitors.F(fl0.p.class);
                }
                if (k3.f231097a.a()) {
                    monitors.F(d3.class);
                }
                if ((f0Var != null ? (y1) f0Var.i(y1.class) : null) != null) {
                    monitors.F(x1.class);
                }
                if ((f0Var != null ? (rg.k1) f0Var.i(rg.k1.class) : null) != null) {
                    monitors.F(rg.w0.class);
                    if (rg.b0.f345237f.c()) {
                        monitors.F(rg.a0.class);
                    }
                    if (rg.g.f345283f.c()) {
                        monitors.F(rg.f.class);
                    }
                    if (t3.f345403f.c()) {
                        monitors.F(s3.class);
                    }
                }
                monitors.H(vg.f.class, 5000L);
            }
        }
        return this;
    }

    public d1 e() {
        if (qy1.d.g().j("clicfg_battery_health_enable", "1", false, true).equals("1")) {
            yg.c1 c1Var = this.f311236a;
            c1Var.F(bh.g.class);
            c1Var.F(yg.j1.class);
            c1Var.F(yg.n3.class);
            if ((c1Var instanceof w0) && "biz".equals(c1Var.f436327s)) {
                String strZ = ((w0) c1Var).z();
                if ("ExplicitBg".equals(strZ) || "ExplicitFg".equals(strZ)) {
                    long jE1 = x8.E1(qy1.d.g().j("clicfg_battery_health_acc_ms", "1", false, true));
                    if (jE1 >= 1) {
                        if (jE1 == 1) {
                            jE1 = "ExplicitBg".equals(strZ) ? sg.l0.f355750i : sg.l0.f355749h;
                        }
                        c1Var.H(bh.g.class, jE1);
                    }
                }
            }
        }
        return this;
    }

    public d1 f(String str) {
        yg.c1 c1Var = this.f311236a;
        if (c1Var instanceof w0) {
            ((w0) c1Var).f436317i.putString("extra_module_name", str);
        }
        return this;
    }

    public d1 g(long j16) {
        boolean zEquals = qy1.d.g().j("clicfg_battery_allpid_enable", "1", false, true).equals("1");
        boolean zEquals2 = qy1.d.g().j("clicfg_battery_thermal_sample_2", "1", false, true).equals("1");
        boolean zEquals3 = qy1.d.g().j("clicfg_battery_cpu_sample", "1", false, true).equals("1");
        yg.c1 c1Var = this.f311236a;
        c1Var.H(yg.t1.class, j16);
        c1Var.H(yg.w1.class, j16);
        c1Var.H(yg.n3.class, j16);
        if (zEquals2) {
            c1Var.H(c2.class, j16);
            c1Var.H(yg.u1.class, j16);
            c1Var.H(k.class, j16);
            c1Var.H(n.class, j16);
            c1Var.H(o.class, j16);
            if (wi.h.f392171a) {
                c1Var.H(l.class, j16);
                c1Var.H(m.class, j16);
            }
        }
        if (zEquals3) {
            c1Var.H(yg.f1.class, j16);
            c1Var.H(yg.r1.class, j16);
        }
        if (zEquals) {
            c1Var.H(JiffiesMonitorFeature$UidJiffiesSnapshot.class, j16);
        }
        return this;
    }

    public d1 h(long j16) {
        yg.c1 c1Var = this.f311236a;
        if (c1Var instanceof w0) {
            ((w0) c1Var).f436317i.putLong("extra_report_during", j16);
        }
        return this;
    }
}
