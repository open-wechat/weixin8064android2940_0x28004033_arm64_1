package sg;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import nh.w0;
import rd5.t0;
import yg.c1;

/* loaded from: classes11.dex */
public final class t {

    /* renamed from: e */
    public static boolean f355768e = true;

    /* renamed from: f */
    public static final oh5.g f355769f = oh5.h.a(m.f355757d);

    /* renamed from: g */
    public static final oh5.g f355770g = oh5.h.a(n.f355758d);

    /* renamed from: h */
    public static final oh5.g f355771h = oh5.h.a(o.f355759d);

    /* renamed from: a */
    public final String f355772a;

    /* renamed from: b */
    public final oh5.g f355773b;

    /* renamed from: c */
    public c1 f355774c;

    /* renamed from: d */
    public int f355775d;

    public t(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f355772a = name;
        this.f355773b = oh5.h.a(s.f355767d);
    }

    public final void a() {
        synchronized (((List) ((oh5.n) this.f355773b).getValue())) {
            this.f355775d = 0;
            c1 c1Var = this.f355774c;
            if (c1Var != null) {
                c1Var.l();
            }
            this.f355774c = null;
            ((t0) t0.f344539d).A("MicroMsg.battery.CpuAlertInspector");
            ph5.h0.A((List) ((oh5.n) this.f355773b).getValue(), r.f355766d);
        }
    }

    public final List b() {
        float fO = dh.m.o();
        List listK = ph5.c0.k(new q(this, 10, 10.0f * fO), new q(this, 20, 7.5f * fO), new q(this, 60, 2.5f * fO), new q(this, 120, fO * 1.25f));
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            ((t0) t0.f344539d).k((q) it.next(), r2.f355763e * 60000, "MicroMsg.battery.CpuAlertInspector");
        }
        return listK;
    }

    public final void c(int i16) {
        w0 w0Var = null;
        if (nl.k.j(nl.k.f312563n, null, 1, null)) {
            m2.j("MicroMsg.battery.CpuAlertInspector", "#start " + this.f355772a + ": loop=" + i16, null);
            wg.u uVarE = nh.d.e();
            if (uVarE != null) {
                w0Var = new w0(uVarE.f391888h, "biz");
                w0Var.f436317i.putString("extra_module_name", this.f355772a);
                w0Var.f436317i.putLong("extra_report_during", 300000L);
                w0Var.F(JiffiesMonitorFeature$UidJiffiesSnapshot.class);
            }
            if (w0Var != null) {
                w0Var.I();
                synchronized (((List) ((oh5.n) this.f355773b).getValue())) {
                    a();
                    this.f355775d = i16;
                    this.f355774c = w0Var;
                    ((List) ((oh5.n) this.f355773b).getValue()).addAll(b());
                }
            }
        }
    }
}
