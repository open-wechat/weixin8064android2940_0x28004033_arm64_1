package com.tencent.mm.feature.performance;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import dh.m;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f63611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nh.h1 f63612e;

    public e(f fVar, nh.h1 h1Var) {
        this.f63611d = fVar;
        this.f63612e = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BatteryMonitorService", "traceBgn: " + this.f63611d.f63620e + ", id=" + this.f63611d.f63619d, null);
        final nh.h1 h1Var = this.f63612e;
        final String str = this.f63611d.f63620e;
        h1Var.getClass();
        wg.u uVarE = nh.d.e();
        final yg.c1 c1Var = uVarE == null ? null : new nh.k1(uVarE.f391888h, "module", str).f311236a;
        if (c1Var != null) {
            final nh.l1 l1Var = new nh.l1(str, c1Var);
            com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.ModuleJiffiesMonitor", "traceBgn: " + l1Var.hashCode(), null);
            synchronized (h1Var.f311253b) {
                final nh.l1 l1Var2 = (nh.l1) ((HashMap) h1Var.f311253b).remove(str);
                if (l1Var2 != null) {
                    final long j16 = (l1Var.f311281a - l1Var2.f311281a) / 60000;
                    com.tencent.mm.sdk.platformtools.m2.s("Matrix.battery.ModuleJiffiesMonitor", "duplicated! deltaMin=" + j16 + ", old=" + l1Var2, null);
                    h1Var.f436284a.f423266f.post(new Runnable() { // from class: nh.h1$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            h1 h1Var2 = h1Var;
                            h1Var2.getClass();
                            m2.s("Matrix.battery.ModuleJiffiesMonitor", "remove dulicated", null);
                            l1 l1Var3 = l1Var2;
                            h1Var2.k(l1Var3, true);
                            long j17 = j16;
                            if (j17 > 0) {
                                zn.a.a(1, "errMoudleProfiler", null, null, "dulicated", l1Var3.f311282b, String.valueOf(j17));
                            }
                        }
                    });
                }
                ((HashMap) h1Var.f311253b).put(str, l1Var);
            }
            h1Var.f436284a.f423266f.post(new Runnable() { // from class: nh.h1$$c
                @Override // java.lang.Runnable
                public final void run() {
                    h1 h1Var2 = h1Var;
                    l1 l1Var3 = l1Var;
                    yg.c1 c1Var2 = c1Var;
                    String str2 = str;
                    h1Var2.getClass();
                    synchronized (l1Var3) {
                        if (!l1Var3.f311284d) {
                            c1Var2.I();
                            if (str2.equals("Finder") || str2.equals("FinderLive")) {
                                final Context contextD = h1Var2.f436284a.d();
                                Map map = wi.i.f392172a;
                                wg.u uVarE2 = d.e();
                                if (uVarE2 != null) {
                                    final int i16 = 3000;
                                    uVarE2.f391888h.f423266f.post(new Runnable() { // from class: wi.i$$a
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final Context context = contextD;
                                            if (m.w(context)) {
                                                return;
                                            }
                                            final int i17 = i16;
                                            i.b("ampInMicro", "batt_amp_micro_pos", "batt_amp_micro_neg", new f4.i() { // from class: wi.i$$b
                                                @Override // f4.i
                                                public final Object get() {
                                                    Context context2 = context;
                                                    if (!m.w(context2)) {
                                                        long jH = m.h(context2);
                                                        if (jH != -1 && jH != 0) {
                                                            return new j(Math.abs(jH) > ((long) i17), false, jH);
                                                        }
                                                    }
                                                    return null;
                                                }
                                            });
                                        }
                                    });
                                }
                            }
                        }
                    }
                }
            });
        }
    }
}
