package sg;

import android.content.Context;
import android.os.Handler;
import com.tencent.matrix.battery.accumulate.AccPowerStats;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import nh.w0;

/* loaded from: classes11.dex */
public final class l0 extends i {

    /* renamed from: f */
    public static final h0 f355747f = new h0(null);

    /* renamed from: g */
    public static final l0 f355748g = new l0();

    /* renamed from: h */
    public static final long f355749h = 300000;

    /* renamed from: i */
    public static final long f355750i = 600000;

    /* renamed from: j */
    public static final long f355751j = 60000;

    /* renamed from: b */
    public boolean f355753b;

    /* renamed from: c */
    public long f355754c;

    /* renamed from: a */
    public final Map f355752a = new HashMap();

    /* renamed from: d */
    public final Runnable f355755d = new j0(this);

    /* renamed from: e */
    public final Runnable f355756e = new i0(this);

    @Override // sg.i, sg.j
    public void a() {
        m2.j("MicroMsg.PowerAccMonitor", "#onClear", null);
        ((HashMap) this.f355752a).clear();
        r4.H("acc-power-stats.bin").d();
        boolean z16 = nl.w.f312609a;
        m2.j("MicroMsg.NotifyPowerInspector", "#clear", null);
        nl.y yVar = nl.w.f312612d;
        yVar.f312637c = 0L;
        yVar.f312640f = 0L;
        nl.y yVar2 = nl.w.f312614f;
        yVar2.f312637c = 0L;
        yVar2.f312640f = 0L;
        nl.y yVar3 = nl.w.f312618j;
        yVar3.f312637c = 0L;
        yVar3.f312640f = 0L;
        nl.w.f312611c = 0L;
        r4.H("notify-inspect.bin").d();
    }

    @Override // sg.i, sg.j
    public void b(boolean z16) {
        m2.j("MicroMsg.PowerAccMonitor", "#onFlushing", null);
        wg.u uVarE = nh.d.e();
        if (uVarE != null) {
            m2.j("MicroMsg.PowerAccMonitor", "schedule SaveStats, delay=600000", null);
            xg.f0 f0Var = uVarE.f391888h;
            Handler handler = f0Var.f423266f;
            Runnable runnable = this.f355755d;
            handler.removeCallbacks(runnable);
            f0Var.f423266f.postDelayed(runnable, 600000L);
            this.f355754c = System.currentTimeMillis();
        }
    }

    @Override // sg.i, sg.j
    public void c(long j16) {
        if (f355747f.a()) {
            synchronized (this.f355752a) {
                m2.j("MicroMsg.PowerAccMonitor", "#report, periodMs=" + j16 + ", size=" + ((HashMap) this.f355752a).size(), null);
                Iterator it = ((HashMap) this.f355752a).entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    AccPowerStats accPowerStats = (AccPowerStats) entry.getValue();
                    k0 k0Var = new k0(accPowerStats, j16, str);
                    kotlin.jvm.internal.o.g(accPowerStats, "<this>");
                    accPowerStats.lock(new tg.a(k0Var, accPowerStats));
                    it.remove();
                }
            }
        }
    }

    @Override // sg.i, sg.j
    public void f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (f355747f.a()) {
            HashMap map = new HashMap();
            r4 r4VarH = r4.H("acc-power-stats.bin");
            String[] strArrB = r4VarH.b();
            if (strArrB != null) {
                for (String str : strArrB) {
                    tg.k kVar = tg.k.f364306a;
                    kotlin.jvm.internal.o.d(str);
                    AccPowerStats accPowerStats = (AccPowerStats) kVar.a(str, AccPowerStats.class, "acc-power-stats.bin");
                    if (accPowerStats != null) {
                        map.put(accPowerStats.getAccName(), accPowerStats);
                    } else {
                        r4VarH.remove(str);
                    }
                }
            }
            synchronized (this.f355752a) {
                ((HashMap) this.f355752a).clear();
                ((HashMap) this.f355752a).putAll(map);
            }
            m2.j("MicroMsg.PowerAccMonitor", "#init, size=" + ((HashMap) this.f355752a).size(), null);
            this.f355753b = true;
            nl.w.c();
        }
    }

    public final void g(String accName, w0 monitors) {
        kotlin.jvm.internal.o.g(accName, "accName");
        kotlin.jvm.internal.o.g(monitors, "monitors");
        m2.j("MicroMsg.PowerAccMonitor", "#collect: ".concat(accName), null);
        Map map = this.f355752a;
        AccPowerStats accPowerStats = (AccPowerStats) ((HashMap) map).get(accName);
        if (accPowerStats == null) {
            accPowerStats = new AccPowerStats(accName);
            ((HashMap) map).put(accName, accPowerStats);
        }
        accPowerStats.acc(monitors);
    }

    public final void h() {
        wg.u uVarE = nh.d.e();
        if (uVarE != null) {
            xg.f0 f0Var = uVarE.f391888h;
            Handler handler = f0Var.f423266f;
            Runnable runnable = this.f355756e;
            handler.removeCallbacks(runnable);
            f0Var.f423266f.postDelayed(runnable, f355751j);
        }
    }

    public final String i() {
        return kotlin.jvm.internal.o.b(qy1.d.g().j("clicfg_battery_acc_power_bg_poll", "0", false, true), "1") ? "ExplicitBgPoll" : "ExplicitBg";
    }

    public final String j() {
        return kotlin.jvm.internal.o.b(qy1.d.g().j("clicfg_battery_acc_power_fg_poll", "0", false, true), "1") ? "ExplicitFgPoll" : "ExplicitFg";
    }
}
