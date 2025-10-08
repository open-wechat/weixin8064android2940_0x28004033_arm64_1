package jh1;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.plugin.backup.roambackup.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.e2;
import com.tencent.wechat.aff.affroam.l1;
import com.tencent.wechat.aff.affroam.s1;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class f0 implements j0 {

    /* renamed from: v */
    public static final Object f279941v = new Object();

    /* renamed from: a */
    public final com.tencent.wechat.aff.affroam.g f279942a;

    /* renamed from: b */
    public final com.tencent.wechat.aff.affroam.r0 f279943b;

    /* renamed from: c */
    public volatile long f279944c;

    /* renamed from: d */
    public long f279945d;

    /* renamed from: e */
    public e2 f279946e;

    /* renamed from: f */
    public Boolean f279947f;

    /* renamed from: g */
    public long f279948g;

    /* renamed from: h */
    public boolean f279949h;

    /* renamed from: i */
    public final long f279950i;

    /* renamed from: j */
    public final Object f279951j;

    /* renamed from: k */
    public com.tencent.wechat.aff.affroam.q0 f279952k;

    /* renamed from: l */
    public i0 f279953l;

    /* renamed from: m */
    public volatile int f279954m;

    /* renamed from: n */
    public long f279955n;

    /* renamed from: o */
    public long f279956o;

    /* renamed from: p */
    public boolean f279957p;

    /* renamed from: q */
    public di5.a f279958q;

    /* renamed from: r */
    public Object f279959r;

    /* renamed from: s */
    public boolean f279960s;

    /* renamed from: t */
    public boolean f279961t;

    /* renamed from: u */
    public boolean f279962u;

    public f0(com.tencent.wechat.aff.affroam.g pkgInfo, com.tencent.wechat.aff.affroam.r0 taskType) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(taskType, "taskType");
        this.f279942a = pkgInfo;
        this.f279943b = taskType;
        this.f279945d = -1L;
        this.f279948g = -1L;
        this.f279950i = pkgInfo.f202440d;
        this.f279951j = new Object();
        this.f279952k = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_INITED;
        this.f279953l = i0.f279969f;
        this.f279960s = true;
    }

    @Override // jh1.j0
    public long a() {
        return this.f279950i;
    }

    @Override // jh1.j0
    public e2 c() {
        return this.f279946e;
    }

    @Override // jh1.j0
    public oh5.l d() {
        oh5.l lVar;
        synchronized (this.f279951j) {
            lVar = new oh5.l(this.f279952k, this.f279953l);
        }
        return lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0014  */
    @Override // jh1.j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f279951j
            monitor-enter(r0)
            com.tencent.wechat.aff.affroam.q0 r1 = r3.f279952k     // Catch: java.lang.Throwable -> L17
            com.tencent.wechat.aff.affroam.q0 r2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_INITED     // Catch: java.lang.Throwable -> L17
            if (r1 == r2) goto L14
            com.tencent.wechat.aff.affroam.q0 r2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_QUIT     // Catch: java.lang.Throwable -> L17
            if (r1 == r2) goto L14
            com.tencent.wechat.aff.affroam.q0 r2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_PAUSED     // Catch: java.lang.Throwable -> L17
            if (r1 != r2) goto L12
            goto L14
        L12:
            r1 = 0
            goto L15
        L14:
            r1 = 1
        L15:
            monitor-exit(r0)
            return r1
        L17:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jh1.f0.e():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0010  */
    @Override // jh1.j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean f() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f279951j
            monitor-enter(r0)
            com.tencent.wechat.aff.affroam.q0 r1 = r3.f279952k     // Catch: java.lang.Throwable -> L13
            com.tencent.wechat.aff.affroam.q0 r2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_COMPLETED     // Catch: java.lang.Throwable -> L13
            if (r1 == r2) goto L10
            com.tencent.wechat.aff.affroam.q0 r2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_STOPPED     // Catch: java.lang.Throwable -> L13
            if (r1 != r2) goto Le
            goto L10
        Le:
            r1 = 0
            goto L11
        L10:
            r1 = 1
        L11:
            monitor-exit(r0)
            return r1
        L13:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jh1.f0.f():boolean");
    }

    public final void g(com.tencent.wechat.aff.affroam.q0 q0Var, i0 i0Var) {
        x1 x1Var;
        com.tencent.wechat.aff.affroam.q0 q0Var2 = this.f279952k;
        int iOrdinal = q0Var.ordinal();
        if (iOrdinal == 1) {
            this.f279962u = false;
            x1Var = x1.f87521t1;
        } else if (iOrdinal == 2) {
            x1Var = (q0Var2 == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_PAUSED || q0Var2 == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_QUIT) ? x1.f87530x1 : x1.f87535z1;
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                if (iOrdinal != 5) {
                    if (iOrdinal != 7) {
                        x1Var = null;
                    } else {
                        if (this.f279962u) {
                            return;
                        }
                        this.f279962u = true;
                        x1Var = x1.f87525v1;
                    }
                } else {
                    if (this.f279962u) {
                        return;
                    }
                    this.f279962u = true;
                    x1Var = x1.f87533y1;
                }
            } else {
                if (this.f279962u) {
                    return;
                }
                this.f279962u = true;
                x1Var = x1.f87523u1;
            }
        } else {
            if (this.f279962u) {
                return;
            }
            this.f279962u = true;
            x1Var = x1.f87527w1;
        }
        x1 x1Var2 = x1Var;
        if (x1Var2 != null) {
            z1.a(z1.f87555a, x1Var2, this.f279942a, this, null, null, new a(this, i0Var), 24, null);
        }
    }

    @Override // jh1.j0
    public long getStartTime() {
        return this.f279945d;
    }

    public int h() {
        com.tencent.wechat.aff.affroam.p0 p0VarA;
        Object obj = this.f279959r;
        com.tencent.wechat.aff.affroam.p0 p0Var = obj instanceof com.tencent.wechat.aff.affroam.p0 ? (com.tencent.wechat.aff.affroam.p0) obj : null;
        if (p0Var == null) {
            return 256;
        }
        e2 e2Var = this.f279946e;
        com.tencent.wechat.aff.affroam.q0 q0Var = (e2Var == null || (p0VarA = e2Var.a()) == null) ? null : p0VarA.f202537g;
        if (q0Var == null) {
            q0Var = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_INITED;
        }
        if (q0Var != com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_PREPARING && q0Var != com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_RUNNING) {
            com.tencent.wechat.aff.affroam.q0 q0Var2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_IMPORTING;
        }
        e2 e2Var2 = new e2();
        this.f279946e = e2Var2;
        m2.j("MicroMsg.BaseRoamTask", "[+] New task, pkgId=" + this.f279950i + " isBackupTask=" + this.f279943b, null);
        int iD = e2Var2.d(p0Var);
        StringBuilder sb6 = new StringBuilder("[+] Initialize task, ret = ");
        sb6.append(iD);
        m2.j("MicroMsg.BaseRoamTask", sb6.toString(), null);
        if (iD != 0) {
            return CdnLogic.kAppTypeFestivalVideo;
        }
        m2.j("MicroMsg.BaseRoamTask", "taskInit pkgId=" + this.f279950i + ", taskType=" + this.f279943b, null);
        e2Var2.j("taskInit@Progress", new m(this));
        e2Var2.k("taskInit@StateChanged", new p(this));
        e2Var2.l("taskInit@TaskCompleted", new s(this));
        this.f279944c = 0L;
        e2Var2.h("taskInit@ConversationCompleted", new t(this));
        e2Var2.i("taskInit@Downgrade", new v(this));
        this.f279959r = e2Var2;
        this.f279958q = new b(this);
        return 0;
    }

    public final void i() {
        i0 i0Var;
        if (!this.f279960s) {
            g(com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_STOPPED, i0.f279969f);
            return;
        }
        di5.a aVar = this.f279958q;
        this.f279958q = null;
        if (aVar == null) {
            return;
        }
        int iIntValue = ((Number) aVar.invoke()).intValue();
        m2.j("MicroMsg.BaseRoamTask", "Run next=" + aVar.getClass().getName() + ", exitCode=" + iIntValue, null);
        if (this.f279958q != null) {
            ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: jh1.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f279921d.i();
                }
            }, n());
            return;
        }
        if (iIntValue == 1) {
            ((rd5.t0) rd5.t0.f344539d).h(new d(this), n());
            return;
        }
        if (iIntValue != 0) {
            if (iIntValue != 104) {
                switch (iIntValue) {
                    case 256:
                        i0Var = i0.f279980t;
                        break;
                    case CdnLogic.kAppTypeFestivalImage /* 257 */:
                        i0Var = i0.f279981u;
                        break;
                    case CdnLogic.kAppTypeFestivalVideo /* 258 */:
                        i0Var = i0.f279982v;
                        break;
                    case 259:
                        i0Var = i0.f279983w;
                        break;
                    default:
                        i0Var = i0.f279979s;
                        break;
                }
            } else {
                i0Var = i0.f279984x;
            }
            ((rd5.t0) rd5.t0.f344539d).h(new e(this, i0Var), n());
        }
    }

    public final void j() {
        String str = this.f279942a.f202443g.f202604e;
        hh1.q qVar = hh1.q.f261632a;
        kotlin.jvm.internal.o.d(str);
        qVar.a(str);
        s1 s1VarC = com.tencent.mm.plugin.backup.roambackup.u.f87310a.c(str);
        if (s1VarC != null) {
            s1VarC.a(new g(this));
        } else {
            m2.e("MicroMsg.BaseRoamTask", "Fail to get device manager, try start task directly.", null);
            s();
        }
    }

    public final boolean k() {
        long j16;
        Object next;
        if (this.f279958q != null) {
            i();
            return true;
        }
        e2 e2Var = this.f279946e;
        if (e2Var != null) {
            com.tencent.wechat.aff.affroam.q0 q0Var = e2Var.a().f202537g;
            m2.j("MicroMsg.BaseRoamTask", "Find a exist task with state = " + q0Var, null);
            if (q0Var == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_PAUSED || q0Var == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_QUIT) {
                this.f279957p = true;
                this.f279959r = e2Var;
                this.f279958q = new h(this);
                i();
                return true;
            }
        }
        ArrayList arrayListC = com.tencent.mm.plugin.backup.roambackup.u.f87310a.d().c();
        kotlin.jvm.internal.o.d(arrayListC);
        Iterator it = arrayListC.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            j16 = this.f279950i;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            com.tencent.wechat.aff.affroam.p0 p0Var = (com.tencent.wechat.aff.affroam.p0) next;
            if (p0Var.f202543p == this.f279943b && p0Var.f202535e == j16) {
                break;
            }
        }
        com.tencent.wechat.aff.affroam.p0 p0Var2 = (com.tencent.wechat.aff.affroam.p0) next;
        StringBuilder sb6 = new StringBuilder("start backup task, pkgId=");
        sb6.append(j16);
        sb6.append(", taskInfo=");
        sb6.append(p0Var2 != null ? p0Var2.f202534d : null);
        m2.j("MicroMsg.BaseRoamTask", sb6.toString(), null);
        if (p0Var2 == null) {
            return false;
        }
        this.f279957p = true;
        this.f279959r = p0Var2;
        this.f279958q = new i(this);
        i();
        return true;
    }

    public int l() {
        Object obj = this.f279959r;
        e2 e2Var = obj instanceof e2 ? (e2) obj : null;
        if (e2Var == null) {
            return 256;
        }
        k kVar = new k(this);
        m2.j("MicroMsg.BaseRoamTask", "[+] Do task, pkgId=" + this.f279950i + ", isResume=" + this.f279957p + " isBackupTask=" + this.f279943b + ", sessionId = " + e2Var.a().f202534d, null);
        this.f279954m = 0;
        synchronized (f279941v) {
            if (this.f279957p) {
                e2Var.e(new x(kVar));
            } else {
                e2Var.f(new y(kVar));
            }
        }
        this.f279959r = null;
        this.f279958q = null;
        return 0;
    }

    public final long m() {
        l1 l1VarB = com.tencent.mm.plugin.backup.roambackup.u.f87310a.b(this.f279950i);
        if (l1VarB == null) {
            return -1L;
        }
        e2 e2Var = this.f279946e;
        if (e2Var == null) {
            return -2L;
        }
        return l1VarB.c(e2Var.a().f202534d);
    }

    public abstract String n();

    public final boolean o() {
        return this.f279943b == com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_AUTO_BACKUP;
    }

    public final synchronized boolean p() {
        Boolean bool = this.f279947f;
        if (bool != null) {
            return bool.booleanValue();
        }
        long j16 = com.tencent.mm.plugin.backup.roambackup.u.f87310a.d().h(this.f279950i).f202526m;
        boolean z16 = j16 > 0 && (System.currentTimeMillis() / ((long) 1000)) - j16 > 604800;
        this.f279947f = Boolean.valueOf(z16);
        m2.j("MicroMsg.BaseRoamTask", "isConsecutiveFailures=" + z16 + ", lastSuccessTime=" + j16, null);
        return z16;
    }

    public final void q(int i16) throws JSONException {
        boolean z16 = this.f279961t;
        long j16 = this.f279950i;
        if (z16) {
            m2.j("MicroMsg.BaseRoamTask", "[sendStatusNotifyToPc] StatusNotify has already sent. pkgId=" + j16, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", i16);
        jSONObject.put("packageId", j16);
        String str = this.f279943b == com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_RESTORE ? "roamLiteStartRestoreResult" : "roamLiteStartBackupResult";
        this.f279961t = true;
        tt.x xVar = (tt.x) bv4.n0.c(tt.x.class);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((o1) xVar).ga(str, string);
    }

    public final void r(com.tencent.wechat.aff.affroam.q0 value) {
        kotlin.jvm.internal.o.g(value, "value");
        com.tencent.wechat.aff.affroam.q0 old = this.f279952k;
        this.f279952k = value;
        kotlin.jvm.internal.o.g(old, "old");
        if (old == value) {
            return;
        }
        m2.j("MicroMsg.BaseRoamTask", "onStateChanged, state changed from " + old + " to " + value + ", pkgId=" + this.f279950i, null);
        com.tencent.wechat.aff.affroam.q0 q0Var = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_PREPARING;
        if (value == q0Var) {
            this.f279955n = System.currentTimeMillis();
        }
        if (old == q0Var && value == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_RUNNING) {
            this.f279956o = System.currentTimeMillis() - this.f279955n;
        }
    }

    public abstract void s();

    @Override // jh1.j0
    public final void start() {
        m2.j("MicroMsg.BaseRoamTask", "start task, pkgId=" + this.f279950i + ", isBackupTask=" + this.f279943b + ", pkgName=" + zg1.c.f444641a.a(this.f279942a) + ", this=" + hashCode(), null);
        ((rd5.t0) rd5.t0.f344539d).i(new z(this), n());
    }

    @Override // jh1.j0
    public final void stop() {
        m2.j("MicroMsg.BaseRoamTask", "stop task, pkgId=" + this.f279950i + ", isBackupTask=" + this.f279943b + ", this=" + hashCode(), null);
        ((rd5.t0) rd5.t0.f344539d).i(new Runnable() { // from class: jh1.a0
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                com.tencent.wechat.aff.affroam.q0 q0Var;
                i0 i0Var;
                f0 f0Var = this.f279916d;
                ((rd5.t0) rd5.t0.f344539d).A(f0Var.n());
                f0Var.f279960s = false;
                f0Var.f279959r = null;
                f0Var.f279958q = null;
                e2 e2Var = f0Var.f279946e;
                if (e2Var == null) {
                    synchronized (f0Var.f279951j) {
                        q0Var = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_STOPPED;
                        i0Var = i0.f279969f;
                        f0Var.g(q0Var, i0Var);
                        f0Var.f279953l = i0Var;
                        f0Var.r(q0Var);
                    }
                    com.tencent.mm.plugin.backup.roambackup.q0.f87256a.o(f0Var, q0Var, i0Var);
                    return;
                }
                com.tencent.wechat.aff.affroam.q0 q0Var2 = e2Var.a().f202537g;
                if (q0Var2 == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_STOPPED || q0Var2 == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_COMPLETED) {
                    m2.s("MicroMsg.BaseRoamTask", "Task has stopped already. state=" + q0Var2, null);
                    ue.e.e(new b0(f0Var));
                    return;
                }
                if (f0Var.f279952k != com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_ERROR) {
                    e2Var.g(new e0(f0Var));
                    return;
                }
                m2.j("MicroMsg.BaseRoamTask", "Falsely stop task. nativeState=" + q0Var2 + ", state=" + f0Var.f279952k + ", error=" + f0Var.f279953l, null);
                ((rd5.t0) rd5.t0.f344539d).h(new c0(f0Var), f0Var.n());
            }
        }, n());
    }
}
