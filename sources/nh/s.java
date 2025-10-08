package nh;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.SparseArray;
import c70.y2;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dh.m;
import fl0.r2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import yh.p$$i;
import yh.r$$a;

/* loaded from: classes11.dex */
public class s extends wg.f {

    /* renamed from: b, reason: collision with root package name */
    public long f311317b;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f311318c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f311319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f311320e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(boolean z16, final Context context, boolean z17) {
        super(z16);
        this.f311319d = context;
        this.f311320e = z17;
        this.f311317b = 0L;
        this.f311318c = new Runnable() { // from class: nh.s$$b
            @Override // java.lang.Runnable
            public final void run() {
                m2.j("Matrix.battery.LifeCycle", "onRefreshHealthStats", null);
                u0.c(context);
            }
        };
    }

    @Override // wg.f, wg.g
    public boolean b(final wg.c cVar, int i16) {
        rd5.u0 u0Var = rd5.t0.f344539d;
        final Context context = this.f311319d;
        ((rd5.t0) u0Var).g(new Runnable() { // from class: nh.s$$d
            /* JADX WARN: Removed duplicated region for block: B:43:0x0173  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x01a6 A[Catch: all -> 0x01c6, TryCatch #1 {all -> 0x01c6, blocks: (B:45:0x0179, B:47:0x0188, B:49:0x019e, B:51:0x01a6, B:53:0x01ac), top: B:61:0x0179 }] */
            /* JADX WARN: Removed duplicated region for block: B:52:0x01ab  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 481
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: nh.s$$d.run():void");
            }
        });
        return false;
    }

    @Override // wg.f, wg.g
    public boolean c(final wg.c cVar, final String str) {
        m2.j("Matrix.battery.LifeCycle", "#onStateChanged", null);
        rd5.u0 u0Var = rd5.t0.f344539d;
        final Context context = this.f311319d;
        final boolean z16 = this.f311320e;
        ((rd5.t0) u0Var).g(new Runnable() { // from class: nh.s$$a
            @Override // java.lang.Runnable
            public final void run() {
                s sVar = this.f311321d;
                sVar.getClass();
                StringBuilder sb6 = new StringBuilder("currStat, charging = ");
                wg.c cVar2 = cVar;
                sb6.append(cVar2.d());
                sb6.append(", fg = ");
                sb6.append(cVar2.e());
                sb6.append(", screenOn = ");
                Context context2 = cVar2.f391848b;
                sb6.append(dh.m.A(context2));
                m2.j("Matrix.battery.LifeCycle", sb6.toString(), null);
                String str2 = str;
                boolean zEquals = "android.os.action.DEVICE_IDLE_MODE_CHANGED".equals(str2);
                final Context context3 = context;
                if (zEquals || dh.e1.a(context3).equals(str2)) {
                    m2.j("Matrix.battery.LifeCycle", "currStat, devIdle = " + dh.m.z(context2) + ", powerSave = " + cVar2.c(), null);
                }
                if ("android.intent.action.ACTION_POWER_CONNECTED".equals(str2) && System.currentTimeMillis() - sVar.f311317b > 3600000) {
                    sVar.f311317b = System.currentTimeMillis();
                    d.f();
                }
                if ("android.intent.action.ACTION_POWER_DISCONNECTED".equals(str2) && Build.VERSION.SDK_INT < 29) {
                    sVar.h();
                    ((y2) bv4.n0.c(y2.class)).getClass();
                }
                if ("android.intent.action.ACTION_POWER_CONNECTED".equals(str2) || "android.intent.action.ACTION_POWER_DISCONNECTED".equals(str2)) {
                    Map map = wi.i.f392172a;
                    wg.u uVarE = d.e();
                    if (uVarE != null) {
                        uVarE.f391888h.f423266f.post(new Runnable() { // from class: wi.i$$c
                            @Override // java.lang.Runnable
                            public final void run() {
                                final Context context4 = context3;
                                if (m.w(context4)) {
                                    i.b("posInCharge", "batt_amp_charge_pos", "batt_amp_charge_neg", new f4.i() { // from class: wi.i$$d
                                        @Override // f4.i
                                        public final Object get() {
                                            Context context5 = context4;
                                            if (m.w(context5)) {
                                                long jH = m.h(context5);
                                                if (jH != -1 && jH != 0) {
                                                    return new j(jH > 0, true, jH);
                                                }
                                            }
                                            return null;
                                        }
                                    });
                                } else {
                                    i.b("posOutOfCharge", "batt_amp_uncharge_pos", "batt_amp_uncharge_neg", new f4.i() { // from class: wi.i$$e
                                        @Override // f4.i
                                        public final Object get() {
                                            Context context5 = context4;
                                            if (!m.w(context5)) {
                                                long jH = m.h(context5);
                                                if (jH != -1 && jH != 0) {
                                                    return new j(jH > 0, false, jH);
                                                }
                                            }
                                            return null;
                                        }
                                    });
                                }
                            }
                        });
                    }
                }
                if (z16) {
                    if ("android.intent.action.SCREEN_OFF".equals(str2)) {
                        ((sg.t) ((oh5.n) sg.t.f355771h).getValue()).c(0);
                    }
                    if ("android.intent.action.SCREEN_ON".equals(str2)) {
                        ((sg.t) ((oh5.n) sg.t.f355771h).getValue()).a();
                    }
                }
            }
        });
        return false;
    }

    @Override // wg.f, wg.h
    public boolean e(final wg.c cVar, final long j16) {
        m2.j("Matrix.battery.LifeCycle", "#onAppLowEnergy, bgMillis=" + j16, null);
        ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: nh.s$$e
            @Override // java.lang.Runnable
            public final void run() {
                m2.j("Matrix.battery.LifeCycle", "isAudioActive: " + rg.y.f345428d.b(), null);
                wg.c cVar2 = cVar;
                if (cVar2.d()) {
                    return;
                }
                if (cVar2.e() && dh.m.A(cVar2.f391848b)) {
                    return;
                }
                boolean zF = xg.b.a().f();
                long j17 = j16;
                if (!zF && !i0.f311270b && j17 >= 300000) {
                    i0.b(true);
                }
                yh.o.a(j17);
            }
        });
        return false;
    }

    @Override // wg.f, wg.g
    public boolean f(wg.c cVar) {
        m2.j("Matrix.battery.LifeCycle", "#onBatteryFullCharged", null);
        ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: nh.s$$c
            @Override // java.lang.Runnable
            public final void run() {
                this.f311327d.h();
                ((y2) bv4.n0.c(y2.class)).getClass();
            }
        });
        return false;
    }

    @Override // wg.f, wg.g
    public boolean g(wg.c cVar, int i16) {
        if (nl.o.c()) {
            xg.b bVarA = xg.b.a();
            if (bVarA.f423249m) {
                String strG = yh.i.g();
                int iC = bVarA.c();
                int iD = bVarA.d();
                r$$a r__a = new r$$a();
                SparseArray sparseArray = yh.s.f436821a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                r__a.accept(linkedHashMap);
                String strA = yh.s.a(linkedHashMap);
                m2.j("Matrix.battery.BatteryReporter", "#statSamplingData", null);
                yh.s.b(0, 5, strG, strA, iC, iD, "samplingData", 0L, "", 0L, "", 0L, bVarA.f423245i, "", bVarA.f423238b, bVarA.f423241e, bVarA.f423246j, "");
            }
        }
        if (i16 >= 430 && ((nl.l.b() || i16 >= 450) && a3.q() && !AppExplicitBackgroundOwner.INSTANCE.isBackground())) {
            List list = yh.p.f436776a;
            xg.b bVarA2 = xg.b.a();
            String strG2 = yh.i.g();
            String strA2 = yh.t.a();
            p$$i p__i = new p$$i();
            SparseArray sparseArray2 = yh.s.f436821a;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            p__i.accept(linkedHashMap2);
            String strA3 = yh.s.a(linkedHashMap2);
            int iU = dh.m.u(a3.f181960a);
            float fA = wi.h.f392171a ? wi.h.a() : 0.0f;
            m2.j("Matrix.battery.BatteryReporter", "#reportThermalException", null);
            yh.s.b(1, 5, strG2, strA3, bVarA2.c(), bVarA2.d(), "thermalException", iU, "oppo", (int) fA, "", i16, strA2, "", 0L, 0L, 0L, "");
            final q1 q1Var = q1.f311306f;
            q1Var.getClass();
            try {
                if (qy1.d.g().j("clicfg_battery_thermal_enable", "1", false, true).equals("1")) {
                    wg.u uVar = q1Var.f311311d;
                    if (uVar != null) {
                        final Handler handler = uVar.f391888h.f423266f;
                        handler.post(new Runnable() { // from class: nh.q1$$a
                            @Override // java.lang.Runnable
                            public final void run() {
                                q1 q1Var2 = q1Var;
                                if (q1Var2.f311308a) {
                                    m2.j("MicroMsg.ThermalExceptionMonitor", "monitor is already running, skip", null);
                                    return;
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                long j16 = q1.f311307g;
                                if (j16 != 0 && jCurrentTimeMillis - j16 < 1800000) {
                                    m2.j("MicroMsg.ThermalExceptionMonitor", "monitor too many, fromLast = " + ((jCurrentTimeMillis - q1.f311307g) / 60000) + "min", null);
                                    return;
                                }
                                m2.j("MicroMsg.ThermalExceptionMonitor", "start watching", null);
                                wg.u uVarE = d.e();
                                yg.c1 c1Var = uVarE == null ? null : new s1(uVarE.f391888h, "alertBatt").f311236a;
                                q1Var2.f311310c = c1Var;
                                if (c1Var != null) {
                                    q1Var2.f311309b = 0;
                                    m2.j("MicroMsg.ThermalExceptionMonitor", "start, loop count: " + (q1Var2.f311309b + 1), null);
                                    q1Var2.f311310c.I();
                                    handler.postDelayed(q1Var2.f311312e, 60000L);
                                    q1Var2.f311308a = true;
                                    q1.f311307g = jCurrentTimeMillis;
                                }
                            }
                        });
                    }
                } else {
                    m2.s("MicroMsg.ThermalExceptionMonitor", "monitor disabled", null);
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void h() {
        ((com.tencent.mm.feature.performance.q) ((y2) bv4.n0.c(y2.class))).getClass();
        r2.f231165a.c(null);
        Handler handler = p.f311290a;
        Runnable runnable = this.f311318c;
        handler.removeCallbacks(runnable);
        p.f311290a.postDelayed(runnable, 300000L);
    }
}
