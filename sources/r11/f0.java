package r11;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Locale;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public abstract class f0 extends k0 {
    public static final AtomicInteger I = new AtomicInteger(0);
    public final AtomicReference A;
    public final AtomicReference B;
    public final e0 C;
    public final Queue D;
    public final AtomicBoolean E;
    public volatile gt4.c F;
    public final Runnable G;
    public final w H;

    /* renamed from: i */
    public final b0 f341395i;

    /* renamed from: m */
    public final x f341396m;

    /* renamed from: n */
    public final c0 f341397n;

    /* renamed from: o */
    public final d0 f341398o;

    /* renamed from: p */
    public final z f341399p;

    /* renamed from: q */
    public final a0 f341400q;

    /* renamed from: r */
    public final y f341401r;

    /* renamed from: s */
    public final gt4.c[] f341402s;

    /* renamed from: t */
    public final gt4.c[] f341403t;

    /* renamed from: u */
    public final String f341404u;

    /* renamed from: v */
    public final AppBrandRuntime f341405v;

    /* renamed from: w */
    public final boolean f341406w;

    /* renamed from: x */
    public final AtomicBoolean f341407x;

    /* renamed from: y */
    public final AtomicBoolean f341408y;

    /* renamed from: z */
    public final AtomicBoolean f341409z;

    public f0(AppBrandRuntime appBrandRuntime) {
        super(String.format(Locale.ENGLISH, "Luggage.AppRunningStateMachine[%s][%d]", appBrandRuntime.f70470m, Integer.valueOf(I.incrementAndGet())), Looper.getMainLooper());
        this.f341407x = new AtomicBoolean(false);
        this.f341408y = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f341409z = atomicBoolean;
        this.A = new AtomicReference(null);
        this.B = new AtomicReference(null);
        this.C = new e0(this, null);
        this.D = new LinkedBlockingQueue();
        this.E = new AtomicBoolean(false);
        this.F = null;
        this.G = new l(this);
        this.H = new w(this, null);
        this.f341404u = this.f255856d;
        this.f341405v = appBrandRuntime;
        gt4.j jVar = this.f255857e;
        if (jVar != null) {
            jVar.f255841b = false;
        }
        this.f341406w = appBrandRuntime.w0();
        y yVar = new y(this, this);
        this.f341401r = yVar;
        z zVar = new z(this, this);
        this.f341399p = zVar;
        a0 a0Var = new a0(this, this);
        this.f341400q = a0Var;
        x xVar = new x(this, this, appBrandRuntime);
        this.f341396m = xVar;
        this.f341395i = new b0(this, this);
        c0 c0Var = new c0(this, this);
        this.f341397n = c0Var;
        d0 d0Var = new d0(this, this);
        this.f341398o = d0Var;
        this.f341402s = new gt4.c[]{yVar, zVar, a0Var, xVar};
        this.f341403t = new gt4.c[]{c0Var, d0Var};
        k kVar = new k(this);
        if (Looper.myLooper() == this.f255857e.getLooper()) {
            kVar.run();
        } else {
            atomicBoolean.set(true);
            this.f255857e.post(kVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void s(r11.f0 r7) {
        /*
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r0 = r7.f341405v
            java.lang.Class<com.tencent.mm.plugin.appbrand.backgroundrunning.y0> r1 = com.tencent.mm.plugin.appbrand.backgroundrunning.y0.class
            com.tencent.mm.plugin.appbrand.jsapi.g0 r0 = r0.Y(r1)
            com.tencent.mm.plugin.appbrand.backgroundrunning.y0 r0 = (com.tencent.mm.plugin.appbrand.backgroundrunning.y0) r0
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L61
            com.tencent.mm.plugin.appbrand.floatball.v r0 = (com.tencent.mm.plugin.appbrand.floatball.v) r0
            java.lang.Class<wt.e0> r3 = wt.e0.class
            bv4.m r3 = bv4.n0.c(r3)
            wt.e0 r3 = (wt.e0) r3
            if (r3 != 0) goto L1b
            goto L49
        L1b:
            vt.i0 r3 = (vt.i0) r3
            zh1.x r3 = r3.da()
            r4 = 0
            if (r3 != 0) goto L2c
            java.lang.String r0 = "MicroMsg.AppBrandFloatBallLogic"
            java.lang.String r3 = "getFloatBallService() failed."
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r4)
            goto L49
        L2c:
            com.tencent.mm.plugin.ball.model.BallInfo r5 = new com.tencent.mm.plugin.ball.model.BallInfo
            com.tencent.mm.plugin.appbrand.k6 r6 = r0.f73732d
            java.lang.String r6 = r6.f70470m
            com.tencent.mm.plugin.appbrand.k6 r0 = r0.f73732d
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig r0 = r0.f70472o
            int r0 = r0.f72851g
            java.lang.String r0 = ji1.n.a(r6, r0)
            r5.<init>(r1, r0, r4)
            r5.f87636f = r1
            com.tencent.mm.plugin.ball.model.BallInfo r0 = r3.p0(r5)
            if (r0 == 0) goto L49
            r0 = r1
            goto L4a
        L49:
            r0 = r2
        L4a:
            java.lang.String r3 = r7.f341404u
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "addKeepFlagAppBrandFloatWindowIfNeed, isInFloatWindow:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r4)
            if (r0 == 0) goto L61
            r11.e0 r0 = r7.C
            r3 = 4
            r11.e0.a(r0, r3)
        L61:
            r11.e0 r0 = r7.C
            int r0 = r0.f341393a
            if (r0 == 0) goto L68
            goto L69
        L68:
            r1 = r2
        L69:
            if (r1 == 0) goto L71
            r11.d0 r0 = r7.f341398o
            r7.y(r0)
            goto L76
        L71:
            r11.c0 r0 = r7.f341397n
            r7.y(r0)
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r11.f0.s(r11.f0):void");
    }

    @Override // gt4.k
    public void g() {
        this.f341408y.set(true);
        w wVar = this.H;
        Set set = wVar.f341465b;
        try {
            a3.f181960a.unregisterReceiver(wVar.f341464a);
        } catch (Exception unused) {
        } catch (Throwable th6) {
            ((t0.d) set).clear();
            throw th6;
        }
        ((t0.d) set).clear();
        if (this.f255857e.getLooper().getThread().getId() != Looper.getMainLooper().getThread().getId()) {
            this.f255857e.post(new j(this));
        }
    }

    @Override // gt4.k
    public boolean j(Message message) {
        int i16 = message.what;
        u uVar = u.NONE;
        return i16 != 1000;
    }

    @Override // gt4.k
    public void n() {
        if (this.f341408y.get()) {
            return;
        }
        this.f341407x.set(true);
        if (Looper.myLooper() == this.f255857e.getLooper()) {
            super.n();
        } else {
            this.f255857e.post(new m(this));
        }
    }

    @Override // gt4.k
    public void q(Message message) {
        m2.e(this.f255856d, " - unhandledMessage: msg.what=%d, msg.obj=%s", Integer.valueOf(message.what), message.obj);
        this.f341409z.set(false);
    }

    public void t(u uVar, Object obj) {
        if (this.f255857e == null) {
            m2.s(this.f341404u, "executeOrPostMessage with cmd[%s], null handler", uVar.name());
            return;
        }
        this.f255857e.removeCallbacks(this.G);
        if (uVar == u.ON_BACKGROUND_AUDIO_STOPPED || uVar == u.ON_BACKGROUND_AUDIO_PREEMPTED) {
            this.f255857e.removeMessages(23);
        }
        this.f341409z.set(true);
        if (Looper.myLooper() == this.f255857e.getLooper() && c() != null && c().what != -2 && !this.f341423h) {
            this.f255857e.dispatchMessage(Message.obtain(this.f255857e, uVar.f341462d, obj));
            ((l) this.G).run();
            return;
        }
        Message messageObtain = Message.obtain(this.f255857e, uVar.f341462d, obj);
        gt4.j jVar = this.f255857e;
        if (jVar != null) {
            jVar.sendMessage(messageObtain);
        }
        this.f255857e.post(this.G);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public r11.b u() {
        /*
            r10 = this;
            gt4.j r0 = r10.f255857e
            r11.b r1 = r11.b.DESTROYED
            if (r0 != 0) goto L7
            return r1
        L7:
            r2 = -1
            boolean r2 = r0.hasMessages(r2)
            if (r2 == 0) goto Lf
            return r1
        Lf:
            java.util.concurrent.atomic.AtomicBoolean r2 = r10.f341408y
            boolean r2 = r2.get()
            if (r2 == 0) goto L18
            return r1
        L18:
            gt4.j r2 = r10.f255857e
            r3 = 0
            if (r2 != 0) goto L1f
            r2 = r3
            goto L24
        L1f:
            r4 = -2
            boolean r2 = r2.hasMessages(r4)
        L24:
            r11.b r4 = r11.b.FOREGROUND
            if (r2 == 0) goto L29
            return r4
        L29:
            java.util.concurrent.atomic.AtomicBoolean r2 = r10.f341409z
            boolean r2 = r2.get()
            r5 = 1
            if (r2 == 0) goto Lbc
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = r0.getLooper()
            if (r2 == r6) goto Lbc
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            r7 = 0
            if (r2 != r6) goto L4a
            java.lang.String r2 = "query from main-looper"
            goto L54
        L4a:
            java.util.concurrent.atomic.AtomicBoolean r2 = r10.E
            boolean r2 = r2.get()
            if (r2 == 0) goto L56
            java.lang.String r2 = "skip flag marked true by outer"
        L54:
            r6 = r5
            goto L58
        L56:
            r6 = r3
            r2 = r7
        L58:
            if (r6 == 0) goto L93
            java.util.concurrent.atomic.AtomicReference r3 = r10.B
            java.lang.Object r3 = r3.get()
            gt4.c r3 = (gt4.c) r3
            java.util.concurrent.atomic.AtomicBoolean r5 = r10.f341408y
            boolean r5 = r5.get()
            java.lang.String r6 = r10.f341404u
            android.os.Looper r0 = r0.getLooper()
            java.lang.Thread r0 = r0.getThread()
            long r7 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2, r3, r7}
            java.lang.String r2 = "getRunningStateExport, pending change in sm-looper(%d) but %s, cached-state=%s, stopped=%b"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r0)
            if (r3 == 0) goto L8e
            r11.b r0 = r10.z(r3)
            return r0
        L8e:
            if (r5 == 0) goto L91
            goto L92
        L91:
            r1 = r4
        L92:
            return r1
        L93:
            r11.n r1 = new r11.n
            r8 = 500(0x1f4, double:2.47E-321)
            r1.<init>(r10, r8, r7)
            java.util.Queue r2 = r10.D
            r2.add(r1)
            com.tencent.mm.sdk.platformtools.q3 r2 = new com.tencent.mm.sdk.platformtools.q3
            android.os.Looper r0 = r0.getLooper()
            r2.<init>(r0)
            java.lang.Object r0 = r1.a(r2)
            r11.b r0 = (r11.b) r0
            java.util.Queue r2 = r10.D
            java.util.concurrent.LinkedBlockingQueue r2 = (java.util.concurrent.LinkedBlockingQueue) r2
            r2.remove(r1)
            if (r0 != 0) goto Lbc
            r11.b r0 = r10.v(r3)
            return r0
        Lbc:
            r11.b r0 = r10.v(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r11.f0.u():r11.b");
    }

    public final b v(boolean z16) {
        if (this.f341408y.get()) {
            return b.DESTROYED;
        }
        gt4.c cVar = (gt4.c) this.A.get();
        if (cVar != null) {
            return z(cVar);
        }
        gt4.c cVar2 = (gt4.c) this.B.get();
        if (cVar2 != null) {
            return z(cVar2);
        }
        if (z16) {
            return z(Thread.currentThread().getId() != this.f255857e.getLooper().getThread().getId() ? (gt4.a) new o(this).a(new q3(this.f255857e.getLooper())) : d());
        }
        return z(this.F);
    }

    public abstract void w(b bVar, b bVar2);

    public abstract void x();

    public final void y(j0 j0Var) {
        this.f341409z.set(false);
        this.A.set(j0Var);
        this.B.set(null);
        p(j0Var);
    }

    public final b z(gt4.a aVar) {
        if (ym5.a.b(this.f341402s, aVar) || (aVar instanceof t)) {
            return b.BACKGROUND;
        }
        if (ym5.a.b(this.f341403t, aVar)) {
            return b.SUSPEND;
        }
        b0 b0Var = this.f341395i;
        b bVar = b.FOREGROUND;
        if (aVar == b0Var) {
            return bVar;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return bVar;
    }
}
