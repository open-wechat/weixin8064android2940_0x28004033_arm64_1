package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.app.ProgressDialog;
import android.os.Build;
import android.os.PowerManager;
import com.tencent.mm.autogen.events.DoingInitContactEvent;
import com.tencent.mm.autogen.events.QueryDoingInitEvent;
import com.tencent.mm.autogen.events.TriggerInitEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.FLock;
import com.tencent.mm.ui.jc;
import dl.dp;
import java.lang.ref.WeakReference;
import tq4.lf;

/* loaded from: classes9.dex */
public class q5 implements com.tencent.mm.modelbase.v0, com.tencent.mm.modelbase.u0 {

    /* renamed from: y, reason: collision with root package name */
    public static boolean f195125y;

    /* renamed from: o, reason: collision with root package name */
    public Activity f195134o;

    /* renamed from: p, reason: collision with root package name */
    public WeakReference f195135p;

    /* renamed from: q, reason: collision with root package name */
    public q f195136q;

    /* renamed from: r, reason: collision with root package name */
    public o5 f195137r;

    /* renamed from: s, reason: collision with root package name */
    public m6 f195138s;

    /* renamed from: u, reason: collision with root package name */
    public final IListener f195140u;

    /* renamed from: v, reason: collision with root package name */
    public final IListener f195141v;

    /* renamed from: w, reason: collision with root package name */
    public FLock f195142w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f195143x;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f195126d = null;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f195127e = null;

    /* renamed from: f, reason: collision with root package name */
    public boolean f195128f = false;

    /* renamed from: g, reason: collision with root package name */
    public final eo.j f195129g = new eo.j();

    /* renamed from: h, reason: collision with root package name */
    public PowerManager.WakeLock f195130h = null;

    /* renamed from: i, reason: collision with root package name */
    public boolean f195131i = false;

    /* renamed from: m, reason: collision with root package name */
    public dv0.m0 f195132m = null;

    /* renamed from: n, reason: collision with root package name */
    public ProgressDialog f195133n = null;

    /* renamed from: t, reason: collision with root package name */
    public final o6 f195139t = new o6();

    public q5() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f195140u = new IListener<QueryDoingInitEvent>(b0Var) { // from class: com.tencent.mm.ui.conversation.InitHelper$1
            {
                this.__eventId = 1192037483;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                dp dpVar = ((QueryDoingInitEvent) iEvent).f51982g;
                this.f194429d.getClass();
                dpVar.getClass();
                return false;
            }
        };
        this.f195141v = new IListener<TriggerInitEvent>(b0Var) { // from class: com.tencent.mm.ui.conversation.InitHelper$2
            {
                this.__eventId = -1308291390;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                q5 q5Var = this.f194430d;
                if (q5Var.f195134o == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "inithelper hasn't initialized", null);
                } else {
                    q5Var.f195128f = false;
                    q5Var.c();
                }
                return false;
            }
        };
        this.f195143x = false;
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var == null || n1Var.getType() != 139) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new j6(this, (int) (j17 != 0 ? (j16 * 100) / j17 : 0L)));
    }

    public final void a() {
        Activity activity = (Activity) this.f195135p.get();
        if (this.f195143x || activity == null) {
            pp4.b.a(activity);
            return;
        }
        this.f195143x = true;
        if (Build.VERSION.SDK_INT < 33 || activity.getApplicationInfo().targetSdkVersion < 33) {
            pp4.b.a(activity);
            return;
        }
        if (pp4.u.d(activity, "android.permission.POST_NOTIFICATIONS", true)) {
            pp4.b.a(activity);
            return;
        }
        if (pp4.u.f("android.permission.POST_NOTIFICATIONS", 160) != 0 && !s3.h.e(activity, "android.permission.POST_NOTIFICATIONS")) {
            pp4.b.a(activity);
            return;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).Ca(160, new u5(this, activity), "android.permission.POST_NOTIFICATIONS");
    }

    public final boolean b(int i16, int i17, int i18) {
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.InitHelper", "account not ready", null);
            return false;
        }
        com.tencent.mm.storage.r2 r2VarQ = nt0.n8.b().q();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_UPDATE_UPDATE_FLAG_LONG;
        long jK1 = com.tencent.mm.sdk.platformtools.x8.k1((Long) r2VarQ.m(y2Var, null), 0L);
        long jK12 = com.tencent.mm.sdk.platformtools.x8.k1((Long) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_UPDATE_UPDATE_TIME_LONG, null), 0L);
        com.tencent.mm.storage.r2 r2VarQ2 = nt0.n8.b().q();
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_UPDATE_UPDATE_VERION_LONG;
        long jK13 = com.tencent.mm.sdk.platformtools.x8.k1((Long) r2VarQ2.m(y2Var2, null), 0L);
        nt0.n8.b().q().x(y2Var, 0L);
        nt0.n8.b().q().x(y2Var2, 0L);
        if (jK13 == lf.f366626g && com.tencent.mm.sdk.platformtools.x8.H1(jK12) < 3600) {
            if (jK1 == 1) {
                if (jc.b(this.f195134o, 4, -17, null)) {
                    return true;
                }
            } else if (jK1 == 2 && jc.b(this.f195134o, 4, -16, null)) {
                return true;
            }
        }
        if (i16 != 4) {
            return false;
        }
        if (i17 != -16 && i17 != -17) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "trigger check update: errCode:%d, sceneType:%d", Integer.valueOf(i17), Integer.valueOf(i18));
        if (yy0.o1.f440458h) {
            com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("system_config_prefs", 0).edit().putLong("recomended_update_ignore", (com.tencent.mm.sdk.platformtools.x8.i1() - 86400) - 1).commit();
        }
        return jc.b(this.f195134o, i16, i17, null);
    }

    public final void c() {
        if (this.f195128f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "summerinit doPreCreate but hasTryDoInitButFailed true ret", null);
            return;
        }
        if (!this.f195130h.isHeld()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.InitHelper", "tryDoInit wakelock.acquire!", null);
            PowerManager.WakeLock wakeLock = this.f195130h;
            ie0.a.c(wakeLock, "com/tencent/mm/ui/conversation/InitHelper", "doInit", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            wakeLock.acquire();
            ie0.a.f(wakeLock, "com/tencent/mm/ui/conversation/InitHelper", "doInit", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        }
        r3 r3Var = ((MainUI) this.f195138s).f194440v;
        if (r3Var != null) {
            r3Var.f195174x0 = true;
        }
        DoingInitContactEvent doingInitContactEvent = new DoingInitContactEvent();
        doingInitContactEvent.f51440g.f212907a = 1;
        doingInitContactEvent.e();
        if (this.f195132m == null) {
            if (cw3.q0.c() != null) {
                com.tencent.mm.plugin.sns.storage.z1 z1Var = (com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c();
                z1Var.getClass();
                SnsMethodCalculate.markStartTimeMs("attachCache", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
                z1Var.f156453d = true;
                SnsMethodCalculate.markEndTimeMs("attachCache", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            }
            this.f195132m = new dv0.m0(this);
            eo.j jVar = this.f195129g;
            jVar.a();
            this.f195132m.hashCode();
            jVar.b();
            nt0.n8.e().g(this.f195132m);
        }
        com.tencent.mm.sdk.platformtools.x3.h(new i6(this));
    }

    public void d() {
        PowerManager.WakeLock wakeLock = this.f195130h;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.InitHelper", "onTabPause wakelock.release!", null);
        PowerManager.WakeLock wakeLock2 = this.f195130h;
        ie0.a.c(wakeLock2, "com/tencent/mm/ui/conversation/InitHelper", "onTabPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        wakeLock2.release();
        ie0.a.f(wakeLock2, "com/tencent/mm/ui/conversation/InitHelper", "onTabPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e() {
        /*
            r9 = this;
            boolean r0 = dv0.b1.b()
            r1 = 0
            if (r0 != 0) goto Lb
            r9.a()
            return r1
        Lb:
            com.tencent.mm.ui.widget.dialog.g0 r0 = r9.f195127e
            if (r0 == 0) goto L16
            boolean r0 = r0.isShowing()
            if (r0 == 0) goto L16
            return r1
        L16:
            rg0.j1.i()
            rg0.b0 r0 = rg0.j1.u()
            r0.getClass()
            rg0.j1.i()
            rg0.m r2 = rg0.j1.b()
            r2.c()
            com.tencent.mm.storage.r2 r2 = r0.f345460g
            r3 = 89
            r4 = 0
            java.lang.Object r2 = r2.l(r3, r4)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = com.tencent.mm.sdk.platformtools.x8.q1(r2)
            r5 = 1
            java.lang.String r6 = "MMKernel.CoreStorage"
            if (r2 == 0) goto L51
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "isDBCorrupted: false, recoveryState: "
            r0.<init>(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r0, r4)
        L4f:
            r0 = r1
            goto L9e
        L51:
            dv0.d2 r2 = dv0.e2.f216291a
            byte[] r2 = r2.a()
            int r2 = r2.length
            if (r2 <= 0) goto L6d
            com.tencent.mm.storage.r2 r2 = r0.f345460g
            r7 = 15
            java.lang.Object r2 = r2.l(r7, r4)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = com.tencent.mm.sdk.platformtools.x8.q1(r2)
            if (r2 != 0) goto L6b
            goto L6d
        L6b:
            r2 = r1
            goto L6e
        L6d:
            r2 = r5
        L6e:
            if (r2 == 0) goto L7e
            java.lang.String r7 = r0.m()
            if (r7 != 0) goto L77
            goto L7e
        L77:
            java.lang.String r0 = "isDBCorrupted: true"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r0, r4)
            r0 = r5
            goto L9e
        L7e:
            com.tencent.mm.storage.r2 r7 = r0.f345460g
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            r7.w(r3, r8)
            com.tencent.mm.storage.r2 r0 = r0.f345460g
            r0.i(r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "isDBCorrupted: false, needInit: "
            r0.<init>(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r0, r4)
            goto L4f
        L9e:
            if (r0 == 0) goto Le4
            com.tencent.mm.ui.widget.dialog.f0 r0 = new com.tencent.mm.ui.widget.dialog.f0
            android.app.Activity r2 = r9.f195134o
            r0.<init>(r2)
            r2 = 2131759832(0x7f1012d8, float:1.9150667E38)
            r0.g(r2)
            android.app.Activity r2 = r9.f195134o
            r3 = 2131759831(0x7f1012d7, float:1.9150665E38)
            java.lang.String r2 = r2.getString(r3)
            com.tencent.mm.ui.widget.dialog.a r3 = r0.f198396b
            r3.f198335s = r2
            r3.A = r1
            r1 = 2131759833(0x7f1012d9, float:1.915067E38)
            r0.f(r1)
            com.tencent.mm.ui.conversation.g6 r1 = new com.tencent.mm.ui.conversation.g6
            r1.<init>(r9)
            com.tencent.mm.ui.widget.dialog.a r2 = r0.f198396b
            r2.E = r1
            r1 = 2131759830(0x7f1012d6, float:1.9150663E38)
            r0.e(r1)
            com.tencent.mm.ui.conversation.f6 r1 = new com.tencent.mm.ui.conversation.f6
            r1.<init>(r9)
            com.tencent.mm.ui.widget.dialog.a r2 = r0.f198396b
            r2.F = r1
            com.tencent.mm.ui.widget.dialog.g0 r0 = r0.a()
            r9.f195127e = r0
            r0.show()
            goto Le7
        Le4:
            r9.c()
        Le7:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.q5.e():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x022d A[ADDED_TO_REGION] */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r27, int r28, java.lang.String r29, com.tencent.mm.modelbase.n1 r30) throws java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1071
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.q5.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
