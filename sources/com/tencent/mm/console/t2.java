package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.Iterator;
import java.util.List;
import yg.o2;

/* loaded from: classes11.dex */
public class t2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        final wg.u uVarE;
        wg.u uVar;
        yg.e3 e3VarI;
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        final int intExtra = intent.getIntExtra("seconds", 1);
        if (intExtra <= 0 || (uVarE = nh.d.e()) == null) {
            return;
        }
        nh.u0.f311338a = false;
        if (!pg.d.c() || (uVar = (wg.u) pg.d.d().a(wg.u.class)) == null || (e3VarI = uVar.f391888h.i(zg.c.class)) == null) {
            return;
        }
        zg.c cVar = (zg.c) e3VarI;
        cVar.o();
        cVar.p(intExtra, new f4.i() { // from class: nh.u0$$v
            @Override // f4.i
            public final Object get() {
                yg.c1 c1Var = new yg.c1(uVarE.f391888h, "topShell");
                c1Var.F(JiffiesMonitorFeature$UidJiffiesSnapshot.class);
                c1Var.F(bh.g.class);
                return c1Var;
            }
        }, new zg.b() { // from class: nh.u0$$x
            @Override // zg.b
            public final boolean a(final yg.c1 c1Var, long j16) {
                List listO = c1Var.o();
                Iterator it = listO.iterator();
                long jLongValue = 0;
                while (it.hasNext()) {
                    jLongValue += ((Long) ((JiffiesMonitorFeature$JiffiesSnapshot) ((o2) it.next()).f436476c).f33974g.f436542a).longValue();
                }
                long j17 = intExtra * 100;
                float fK = zg.c.k(jLongValue, j17);
                xg.u uVar2 = new xg.u();
                uVar2.i();
                StringBuilder sb6 = uVar2.f423316a;
                sb6.append((Object) "| TOP Thread\tpidNum=");
                sb6.append(Integer.valueOf(listO.size()));
                sb6.append((Object) "\tcpuLoad=");
                int i16 = 1;
                sb6.append((Object) zg.c.m(fK, 1));
                sb6.append((Object) "%");
                uVar2.a("\n");
                Iterator it5 = listO.iterator();
                while (it5.hasNext()) {
                    o2 o2Var = (o2) it5.next();
                    if (o2Var.b()) {
                        uVar2.b("Proc");
                        JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot = (JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c;
                        uVar2.h("pid", String.valueOf(jiffiesMonitorFeature$JiffiesSnapshot.f33971d));
                        uVar2.h("cmm", String.valueOf(jiffiesMonitorFeature$JiffiesSnapshot.f33973f));
                        uVar2.h("load", zg.c.m(zg.c.k(((Long) jiffiesMonitorFeature$JiffiesSnapshot.f33974g.f436542a).longValue(), j17), i16) + "%");
                        uVar2.c("Thread(" + jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a.size() + ")");
                        uVar2.g("  TID\tLOAD \tSTATUS \tTHREAD_NAME \tJIFFY");
                        for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry : jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a) {
                            long jLongValue2 = ((Long) threadJiffiesEntry.f436542a).longValue();
                            sb6.append((Object) "|   -> ");
                            sb6.append((Object) zg.c.l(String.valueOf(threadJiffiesEntry.f33978b), 5));
                            sb6.append((Object) "\t");
                            Iterator it6 = it5;
                            sb6.append((Object) zg.c.l(zg.c.m(zg.c.k(jLongValue2, j17), 1), 4));
                            sb6.append((Object) "\t");
                            sb6.append((Object) (threadJiffiesEntry.f33980d ? "+" : "~"));
                            sb6.append((Object) "/");
                            sb6.append((Object) threadJiffiesEntry.f33981e);
                            sb6.append((Object) "\t");
                            sb6.append((Object) zg.c.l(threadJiffiesEntry.f33979c, 16));
                            sb6.append((Object) "\t");
                            sb6.append(Long.valueOf(jLongValue2));
                            sb6.append((Object) "\t");
                            uVar2.a("\n");
                            it5 = it6;
                        }
                    }
                    it5 = it5;
                    i16 = 1;
                }
                uVar2.f();
                try {
                    vi.j.c("HealthStatsHelper", "%s", "\t\n" + uVar2);
                } catch (Throwable th6) {
                    vi.j.d("HealthStatsHelper", th6, "log format error", new Object[0]);
                }
                c1Var.u(bh.g.class, new dh.t0() { // from class: nh.u0$$b0
                    @Override // dh.t0
                    public final void accept(Object obj) {
                        u0.f(a3.f181960a, (bh.g) ((o2) obj).f436476c, c1Var);
                    }
                });
                return u0.f311338a;
            }
        });
    }
}
