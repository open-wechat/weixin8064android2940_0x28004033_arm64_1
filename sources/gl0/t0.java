package gl0;

import android.content.Context;
import android.os.Process;
import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import fl0.j4;
import fl0.k4;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class t0 extends sg.i {

    /* renamed from: j */
    public static final t f254211j = new t(null);

    /* renamed from: k */
    public static final t0 f254212k = new t0();

    /* renamed from: a */
    public boolean f254213a;

    /* renamed from: b */
    public int f254214b;

    /* renamed from: c */
    public int f254215c;

    /* renamed from: d */
    public long f254216d;

    /* renamed from: e */
    public long f254217e;

    /* renamed from: g */
    public long f254219g;

    /* renamed from: h */
    public long f254220h;

    /* renamed from: f */
    public final AccProcLifeStats f254218f = new AccProcLifeStats();

    /* renamed from: i */
    public final oh5.g f254221i = oh5.h.b(oh5.i.f319903d, u.f254229d);

    public static final String g(t0 t0Var, long j16) {
        t0Var.getClass();
        String str = new SimpleDateFormat("HH:mm:ss", Locale.ENGLISH).format(new Date(j16));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }

    @Override // sg.i, sg.j
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "#onClear", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "#clear", null);
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            i().archiveStartUpCosts();
        }
        i().clear();
        r4.G().putLong("battery-accproclife-clear-last-ms", System.currentTimeMillis());
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "#deleteSaved", null);
            hl0.f0.a().d();
            ti1.q0 q0Var = (ti1.q0) ((co4.q) bv4.n0.c(co4.q.class));
            q0Var.getClass();
            ((rd5.t0) rd5.t0.f344539d).g(new ti1.h0(q0Var));
        }
    }

    @Override // sg.i, sg.j
    public void b(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "#onFlushing: " + z16, null);
        if (z16) {
            h();
            return;
        }
        q3 q3Var = q3.f254175g;
        q3Var.h();
        q3.j(q3Var, 600000L, null, 2, null);
        ((rd5.t0) rd5.t0.f344539d).g(v.f254235d);
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x02be  */
    @Override // sg.i, sg.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(long r25) {
        /*
            Method dump skipped, instructions count: 1212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gl0.t0.c(long):void");
    }

    @Override // sg.i, sg.j
    public void e() {
        if (com.tencent.mm.sdk.platformtools.a3.s()) {
            ((com.tencent.mm.plugin.zero.t0) bv4.n0.c(com.tencent.mm.plugin.zero.t0.class)).p1();
        }
    }

    @Override // sg.i, sg.j
    public void f(Context context) {
        int iJ;
        kotlin.jvm.internal.o.g(context, "context");
        boolean zA = f254211j.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "support " + com.tencent.mm.app.z.f51272c + ": " + zA, null);
        if (zA) {
            i().init();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "load bgMs: " + i().getAccBgMs(), null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "load bgMs: " + i().getAccFgMs(), null);
            if (com.tencent.mm.sdk.platformtools.a3.q()) {
                ((com.tencent.mm.feature.performance.r4) ((lf3.h) bv4.n0.c(lf3.h.class))).getClass();
                p1.f254161d.a().k(false);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j16 = r4.G().getLong("battery-accproclife-suicide-last-ms", 0L);
                if (j16 != 0) {
                    r4.G().putLong("battery-accproclife-suicide-last-ms", 0L);
                    i().setAccDeadDuringMs(i().getAccDeadDuringMs() + (jCurrentTimeMillis - j16));
                    k4 k4Var = k4.f231100a;
                    if (r4.G().getBoolean("key_process_track_starting", false)) {
                        k4Var.a();
                    }
                    ((rd5.t0) rd5.t0.f344539d).g(new j4(jCurrentTimeMillis, j16));
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "load recycle: deadMs=" + i().getAccDeadDuringMs() + ", deadCount=" + i().getAccDeadCount() + ", continuousCount=" + i().getAccContinuousRecycleCount(), null);
                if (rg0.j1.h()) {
                    rg0.j1.i().c(new w(this));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.proc.AccMonitor", "MMKernel was not initialized, startup cost will not be record.", null);
                }
                ((rd5.t0) rd5.t0.f344539d).j(x.f254242d, 60000L);
            }
            if (com.tencent.mm.sdk.platformtools.a3.q()) {
                ((rd5.t0) rd5.t0.f344539d).g(z.f254250d);
                p1 p1VarA = p1.f254161d.a();
                a0 a0Var = new a0();
                p1VarA.getClass();
                synchronized (p1VarA.f()) {
                    p1VarA.f().add(a0Var);
                }
            }
            if (com.tencent.mm.sdk.platformtools.a3.s()) {
                p1 p1VarA2 = p1.f254161d.a();
                b0 b0Var = new b0(this);
                p1VarA2.getClass();
                synchronized (p1VarA2.f()) {
                    p1VarA2.f().add(b0Var);
                }
                co4.q qVar = (co4.q) bv4.n0.c(co4.q.class);
                c0 c0Var = new c0(this);
                ti1.q0 q0Var = (ti1.q0) qVar;
                q0Var.getClass();
                synchronized (q0Var.ga()) {
                    q0Var.ga().add(c0Var);
                }
            }
            if ((com.tencent.mm.sdk.platformtools.a3.q() || com.tencent.mm.sdk.platformtools.a3.s()) && (iJ = j()) > 0) {
                ((rd5.t0) rd5.t0.f344539d).g(new d0(iJ, this));
            }
            w1 w1Var = a3.f254075d;
            a3 a3VarA = w1Var.a();
            a3VarA.getClass();
            if (j2.f254112b.a()) {
                ((rd5.t0) rd5.t0.f344539d).g(new v2(a3VarA));
            }
            if (w1Var.a().f() >= 0) {
                AppDeepBackgroundOwner.INSTANCE.addLifecycleCallback(new e0(this));
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.AccMonitor", "deepBg mode is disabled: getDeepBgSuicideMin=" + w1Var.a().f(), null);
            }
            AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new f0(this));
            if (com.tencent.mm.sdk.platformtools.a3.q() || com.tencent.mm.sdk.platformtools.a3.s()) {
                if (wg.t.f391875k == null) {
                    synchronized ("Matrix.battery.LifeCycle") {
                        if (wg.t.f391875k == null) {
                            throw new IllegalStateException("Call #init() first!".toString());
                        }
                    }
                }
                wg.t tVar = wg.t.f391875k;
                kotlin.jvm.internal.o.d(tVar);
                tVar.b(new j0(context));
            }
            h();
        }
    }

    public final void h() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "#flushing", null);
        q3 q3Var = q3.f254175g;
        q3Var.h();
        q3.i(q3Var, null, 1, null);
    }

    public final AccProcLifeStats i() {
        return (AccProcLifeStats) this.f254221i.getValue();
    }

    public final int j() {
        if (this.f254216d <= 0) {
            String str = "battery-accproclife-lastpid-" + yh.i.g();
            this.f254215c = r4.G().getInt(str, 0);
            this.f254216d = System.currentTimeMillis();
            r4.G().putInt(str, Process.myPid());
        }
        return this.f254215c;
    }

    public final void k() {
        long jL = nl.k.l(nl.k.Z, null, 1, null);
        if (jL > 0) {
            long j16 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
            long j17 = jL * j16;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j18 = this.f254217e;
            if ((1 <= j18 && j18 < jCurrentTimeMillis) && jCurrentTimeMillis - (j18 + j17) >= 600000) {
                long j19 = jCurrentTimeMillis - j18;
                long j26 = j19 - j17;
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.AccMonitor", "maybe HIBERNATE: gap expected=" + (j17 / j16) + "min, actual=" + (j19 / j16) + "min, hibernate=" + (j26 / j16) + "min", null);
                i().collectHibernateTime(j26);
            }
            this.f254217e = jCurrentTimeMillis;
            hl0.f0.a().putLong("battery-accproclife-lastpid-alivets-" + Process.myPid(), jCurrentTimeMillis);
            q3.j(q3.f254184s, j17, null, 2, null);
        }
    }

    public final AccProcLifeStats l(String procName) {
        kotlin.jvm.internal.o.g(procName, "procName");
        if (kotlin.jvm.internal.o.b(com.tencent.mm.app.z.f51272c, procName)) {
            return i();
        }
        if (kotlin.jvm.internal.o.b(procName, com.tencent.mm.app.z.f51272c)) {
            h();
        } else {
            com.tencent.mm.ipcinvoker.d0.f(procName, new IPCVoid(), y0.class);
        }
        return hl0.f0.b(procName);
    }
}
