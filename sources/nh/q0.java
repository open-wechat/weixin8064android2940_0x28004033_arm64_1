package nh;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f311300a;

    /* renamed from: b, reason: collision with root package name */
    public yg.c1 f311301b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f311302c = false;

    public q0(String str) {
        this.f311300a = str;
    }

    public void a() {
        m2.j("MicroMsg.BusinessJiffiesMonitor", "finish: " + this.f311300a, null);
        synchronized (this) {
            this.f311302c = true;
        }
        wg.u uVarE = d.e();
        if (uVarE == null) {
            m2.j("MicroMsg.BusinessJiffiesMonitor", "finish, plugin is nul", null);
            return;
        }
        yg.c1 c1Var = this.f311301b;
        if (c1Var == null) {
            m2.j("MicroMsg.BusinessJiffiesMonitor", "finish, monitor is nul", null);
            return;
        }
        if (c1Var instanceof w0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            yg.c1 c1Var2 = this.f311301b;
            long j16 = jUptimeMillis - c1Var2.f436326r;
            if (j16 <= ((w0) c1Var2).f436317i.getLong("extra_report_during", Math.max(d.f311220m, 10000L))) {
                m2.j("MicroMsg.BusinessJiffiesMonitor", "skip finish, duringMs = " + j16, null);
                this.f311301b.a();
                return;
            }
        }
        uVarE.f391888h.f423266f.post(new Runnable() { // from class: nh.q0$$a
            /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    r9 = this;
                    nh.q0 r0 = r9.f311303d
                    yg.c1 r1 = r0.f311301b
                    if (r1 == 0) goto L91
                    r1.l()
                    sg.l0 r1 = sg.l0.f355748g
                    yg.c1 r2 = r0.f311301b
                    nh.w0 r2 = (nh.w0) r2
                    r1.getClass()
                    java.lang.String r3 = "monitors"
                    kotlin.jvm.internal.o.g(r2, r3)
                    boolean r3 = r1.f355753b
                    r4 = 0
                    if (r3 != 0) goto L1d
                    goto L36
                L1d:
                    java.lang.String r3 = r2.z()
                    java.lang.String r5 = r1.i()
                    boolean r5 = kotlin.jvm.internal.o.b(r5, r3)
                    if (r5 != 0) goto L38
                    java.lang.String r5 = r1.j()
                    boolean r3 = kotlin.jvm.internal.o.b(r5, r3)
                    if (r3 == 0) goto L36
                    goto L38
                L36:
                    r3 = r4
                    goto L39
                L38:
                    r3 = 1
                L39:
                    if (r3 == 0) goto L7f
                    java.util.Map r3 = r1.f355752a
                    monitor-enter(r3)
                    java.lang.String r5 = r2.z()     // Catch: java.lang.Throwable -> L7c
                    java.lang.String r6 = r1.i()     // Catch: java.lang.Throwable -> L7c
                    boolean r6 = kotlin.jvm.internal.o.b(r6, r5)     // Catch: java.lang.Throwable -> L7c
                    if (r6 != 0) goto L56
                    java.lang.String r6 = r1.j()     // Catch: java.lang.Throwable -> L7c
                    boolean r5 = kotlin.jvm.internal.o.b(r6, r5)     // Catch: java.lang.Throwable -> L7c
                    if (r5 == 0) goto L6b
                L56:
                    java.lang.String r5 = "Overall"
                    r1.g(r5, r2)     // Catch: java.lang.Throwable -> L7c
                    xg.b r5 = r2.f436320l     // Catch: java.lang.Throwable -> L7c
                    if (r5 == 0) goto L6b
                    long r5 = r5.f423250n     // Catch: java.lang.Throwable -> L7c
                    r7 = 600000(0x927c0, double:2.964394E-318)
                    int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                    if (r5 < 0) goto L6b
                    r1.h()     // Catch: java.lang.Throwable -> L7c
                L6b:
                    java.lang.String r5 = yh.i.c(r2)     // Catch: java.lang.Throwable -> L7c
                    java.lang.String r6 = "configureReportName(...)"
                    kotlin.jvm.internal.o.f(r5, r6)     // Catch: java.lang.Throwable -> L7c
                    r1.g(r5, r2)     // Catch: java.lang.Throwable -> L7c
                    monitor-exit(r3)
                    r1.b(r4)
                    goto L7f
                L7c:
                    r0 = move-exception
                    monitor-exit(r3)
                    throw r0
                L7f:
                    yg.c1 r1 = r0.f311301b
                    nh.q0$$c r2 = new nh.q0$$c
                    r2.<init>()
                    r1.q(r2)
                    yg.c1 r1 = r0.f311301b
                    r1.b()
                    r1 = 0
                    r0.f311301b = r1
                L91:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: nh.q0$$a.run():void");
            }
        });
    }

    public void b() {
        m2.j("MicroMsg.BusinessJiffiesMonitor", "start: " + this.f311300a, null);
        wg.u uVarE = d.e();
        if (uVarE != null) {
            uVarE.f391888h.f423266f.post(new Runnable() { // from class: nh.q0$$b
                @Override // java.lang.Runnable
                public final void run() {
                    q0 q0Var = this.f311304d;
                    synchronized (q0Var) {
                        yg.c1 c1Var = null;
                        if (q0Var.f311302c) {
                            m2.j("MicroMsg.BusinessJiffiesMonitor", "start skip, name = " + q0Var.f311300a, null);
                        } else {
                            m2.j("MicroMsg.BusinessJiffiesMonitor", "start, name = " + q0Var.f311300a, null);
                            String str = q0Var.f311300a;
                            wg.u uVarE2 = d.e();
                            if (uVarE2 != null) {
                                c1Var = new r0(uVarE2.f391888h, "biz", str).f311236a;
                            }
                            q0Var.f311301b = c1Var;
                            if (c1Var != null) {
                                c1Var.I();
                            }
                        }
                    }
                }
            });
        }
    }
}
