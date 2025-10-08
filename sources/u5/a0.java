package u5;

import android.content.Context;
import android.database.SQLException;
import androidx.work.ListenableWorker;
import androidx.work.impl.WorkDatabase;
import c6.g0;
import c6.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import t5.q0;
import t5.x0;

/* loaded from: classes11.dex */
public class a0 implements Runnable {

    /* renamed from: z, reason: collision with root package name */
    public static final String f369901z = t5.a0.e("WorkerWrapper");

    /* renamed from: d, reason: collision with root package name */
    public final Context f369902d;

    /* renamed from: e, reason: collision with root package name */
    public final String f369903e;

    /* renamed from: f, reason: collision with root package name */
    public final List f369904f;

    /* renamed from: g, reason: collision with root package name */
    public final x0 f369905g;

    /* renamed from: h, reason: collision with root package name */
    public c6.w f369906h;

    /* renamed from: m, reason: collision with root package name */
    public final f6.a f369908m;

    /* renamed from: o, reason: collision with root package name */
    public final t5.d f369910o;

    /* renamed from: p, reason: collision with root package name */
    public final b6.a f369911p;

    /* renamed from: q, reason: collision with root package name */
    public final WorkDatabase f369912q;

    /* renamed from: r, reason: collision with root package name */
    public final c6.x f369913r;

    /* renamed from: s, reason: collision with root package name */
    public final c6.b f369914s;

    /* renamed from: t, reason: collision with root package name */
    public final i0 f369915t;

    /* renamed from: u, reason: collision with root package name */
    public List f369916u;

    /* renamed from: v, reason: collision with root package name */
    public String f369917v;

    /* renamed from: y, reason: collision with root package name */
    public volatile boolean f369920y;

    /* renamed from: n, reason: collision with root package name */
    public t5.y f369909n = new t5.v();

    /* renamed from: w, reason: collision with root package name */
    public final e6.m f369918w = new e6.m();

    /* renamed from: x, reason: collision with root package name */
    public ma.a f369919x = null;

    /* renamed from: i, reason: collision with root package name */
    public ListenableWorker f369907i = null;

    public a0(z zVar) {
        this.f369902d = zVar.f369979a;
        this.f369908m = zVar.f369981c;
        this.f369911p = zVar.f369980b;
        this.f369903e = zVar.f369984f;
        this.f369904f = zVar.f369985g;
        this.f369905g = zVar.f369986h;
        this.f369910o = zVar.f369982d;
        WorkDatabase workDatabase = zVar.f369983e;
        this.f369912q = workDatabase;
        this.f369913r = workDatabase.n();
        this.f369914s = workDatabase.i();
        this.f369915t = workDatabase.o();
    }

    public final void a(t5.y yVar) {
        boolean z16 = yVar instanceof t5.x;
        String str = f369901z;
        if (!z16) {
            if (yVar instanceof t5.w) {
                t5.a0.c().d(str, String.format("Worker result RETRY for %s", this.f369917v), new Throwable[0]);
                d();
                return;
            }
            t5.a0.c().d(str, String.format("Worker result FAILURE for %s", this.f369917v), new Throwable[0]);
            if (this.f369906h.c()) {
                e();
                return;
            } else {
                h();
                return;
            }
        }
        t5.a0.c().d(str, String.format("Worker result SUCCESS for %s", this.f369917v), new Throwable[0]);
        if (this.f369906h.c()) {
            e();
            return;
        }
        c6.b bVar = this.f369914s;
        String str2 = this.f369903e;
        c6.x xVar = this.f369913r;
        WorkDatabase workDatabase = this.f369912q;
        workDatabase.c();
        try {
            ((g0) xVar).p(q0.SUCCEEDED, str2);
            ((g0) xVar).n(str2, ((t5.x) this.f369909n).f361529a);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = ((ArrayList) ((c6.d) bVar).a(str2)).iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (((g0) xVar).f(str3) == q0.BLOCKED && ((c6.d) bVar).b(str3)) {
                    t5.a0.c().d(str, String.format("Setting status to enqueued for %s", str3), new Throwable[0]);
                    ((g0) xVar).p(q0.ENQUEUED, str3);
                    ((g0) xVar).o(str3, jCurrentTimeMillis);
                }
            }
            workDatabase.h();
        } finally {
            workDatabase.f();
            f(false);
        }
    }

    public final void b(String str) throws SQLException {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            c6.x xVar = this.f369913r;
            if (((g0) xVar).f(str2) != q0.CANCELLED) {
                ((g0) xVar).p(q0.FAILED, str2);
            }
            linkedList.addAll(((c6.d) this.f369914s).a(str2));
        }
    }

    public void c() {
        boolean zI = i();
        String str = this.f369903e;
        WorkDatabase workDatabase = this.f369912q;
        if (!zI) {
            workDatabase.c();
            try {
                q0 q0VarF = ((g0) this.f369913r).f(str);
                ((c6.u) workDatabase.m()).a(str);
                if (q0VarF == null) {
                    f(false);
                } else if (q0VarF == q0.RUNNING) {
                    a(this.f369909n);
                } else if (!q0VarF.h()) {
                    d();
                }
                workDatabase.h();
            } finally {
                workDatabase.f();
            }
        }
        List list = this.f369904f;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((f) it.next()).b(str);
            }
            g.a(this.f369910o, workDatabase, list);
        }
    }

    public final void d() {
        String str = this.f369903e;
        c6.x xVar = this.f369913r;
        WorkDatabase workDatabase = this.f369912q;
        workDatabase.c();
        try {
            ((g0) xVar).p(q0.ENQUEUED, str);
            ((g0) xVar).o(str, System.currentTimeMillis());
            ((g0) xVar).l(str, -1L);
            workDatabase.h();
        } finally {
            workDatabase.f();
            f(true);
        }
    }

    public final void e() {
        String str = this.f369903e;
        c6.x xVar = this.f369913r;
        WorkDatabase workDatabase = this.f369912q;
        workDatabase.c();
        try {
            ((g0) xVar).o(str, System.currentTimeMillis());
            ((g0) xVar).p(q0.ENQUEUED, str);
            ((g0) xVar).m(str);
            ((g0) xVar).l(str, -1L);
            workDatabase.h();
        } finally {
            workDatabase.f();
            f(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(boolean r6) {
        /*
            r5 = this;
            androidx.work.impl.WorkDatabase r0 = r5.f369912q
            r0.c()
            androidx.work.impl.WorkDatabase r0 = r5.f369912q     // Catch: java.lang.Throwable -> L9e
            c6.x r0 = r0.n()     // Catch: java.lang.Throwable -> L9e
            c6.g0 r0 = (c6.g0) r0     // Catch: java.lang.Throwable -> L9e
            r0.getClass()     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"
            r2 = 0
            e5.u r1 = e5.u.c(r1, r2)     // Catch: java.lang.Throwable -> L9e
            e5.q r0 = r0.f19712a     // Catch: java.lang.Throwable -> L9e
            r0.b()     // Catch: java.lang.Throwable -> L9e
            r3 = 0
            android.database.Cursor r0 = g5.b.a(r0, r1, r2, r3)     // Catch: java.lang.Throwable -> L9e
            boolean r3 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L96
            r4 = 1
            if (r3 == 0) goto L30
            int r3 = r0.getInt(r2)     // Catch: java.lang.Throwable -> L96
            if (r3 == 0) goto L30
            r3 = r4
            goto L31
        L30:
            r3 = r2
        L31:
            r0.close()     // Catch: java.lang.Throwable -> L9e
            r1.f()     // Catch: java.lang.Throwable -> L9e
            if (r3 != 0) goto L40
            android.content.Context r0 = r5.f369902d     // Catch: java.lang.Throwable -> L9e
            java.lang.Class<androidx.work.impl.background.systemalarm.RescheduleReceiver> r1 = androidx.work.impl.background.systemalarm.RescheduleReceiver.class
            d6.h.a(r0, r1, r2)     // Catch: java.lang.Throwable -> L9e
        L40:
            if (r6 == 0) goto L5c
            c6.x r0 = r5.f369913r     // Catch: java.lang.Throwable -> L9e
            t5.q0 r1 = t5.q0.ENQUEUED     // Catch: java.lang.Throwable -> L9e
            java.lang.String[] r3 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L9e
            java.lang.String r4 = r5.f369903e     // Catch: java.lang.Throwable -> L9e
            r3[r2] = r4     // Catch: java.lang.Throwable -> L9e
            c6.g0 r0 = (c6.g0) r0     // Catch: java.lang.Throwable -> L9e
            r0.p(r1, r3)     // Catch: java.lang.Throwable -> L9e
            c6.x r0 = r5.f369913r     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = r5.f369903e     // Catch: java.lang.Throwable -> L9e
            c6.g0 r0 = (c6.g0) r0     // Catch: java.lang.Throwable -> L9e
            r2 = -1
            r0.l(r1, r2)     // Catch: java.lang.Throwable -> L9e
        L5c:
            c6.w r0 = r5.f369906h     // Catch: java.lang.Throwable -> L9e
            if (r0 == 0) goto L82
            androidx.work.ListenableWorker r0 = r5.f369907i     // Catch: java.lang.Throwable -> L9e
            if (r0 == 0) goto L82
            boolean r0 = r0.c()     // Catch: java.lang.Throwable -> L9e
            if (r0 == 0) goto L82
            b6.a r0 = r5.f369911p     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = r5.f369903e     // Catch: java.lang.Throwable -> L9e
            u5.e r0 = (u5.e) r0     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r2 = r0.f369937q     // Catch: java.lang.Throwable -> L9e
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L9e
            java.util.Map r3 = r0.f369932i     // Catch: java.lang.Throwable -> L7f
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch: java.lang.Throwable -> L7f
            r3.remove(r1)     // Catch: java.lang.Throwable -> L7f
            r0.g()     // Catch: java.lang.Throwable -> L7f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7f
            goto L82
        L7f:
            r6 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7f
            throw r6     // Catch: java.lang.Throwable -> L9e
        L82:
            androidx.work.impl.WorkDatabase r0 = r5.f369912q     // Catch: java.lang.Throwable -> L9e
            r0.h()     // Catch: java.lang.Throwable -> L9e
            androidx.work.impl.WorkDatabase r0 = r5.f369912q
            r0.f()
            e6.m r0 = r5.f369918w
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r0.i(r6)
            return
        L96:
            r6 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L9e
            r1.f()     // Catch: java.lang.Throwable -> L9e
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r6 = move-exception
            androidx.work.impl.WorkDatabase r0 = r5.f369912q
            r0.f()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: u5.a0.f(boolean):void");
    }

    public final void g() {
        g0 g0Var = (g0) this.f369913r;
        String str = this.f369903e;
        q0 q0VarF = g0Var.f(str);
        q0 q0Var = q0.RUNNING;
        String str2 = f369901z;
        if (q0VarF == q0Var) {
            t5.a0.c().a(str2, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", str), new Throwable[0]);
            f(true);
        } else {
            t5.a0.c().a(str2, String.format("Status for %s is %s; not doing any work", str, q0VarF), new Throwable[0]);
            f(false);
        }
    }

    public void h() {
        String str = this.f369903e;
        WorkDatabase workDatabase = this.f369912q;
        workDatabase.c();
        try {
            b(str);
            ((g0) this.f369913r).n(str, ((t5.v) this.f369909n).f361527a);
            workDatabase.h();
        } finally {
            workDatabase.f();
            f(false);
        }
    }

    public final boolean i() {
        if (!this.f369920y) {
            return false;
        }
        t5.a0.c().a(f369901z, String.format("Work interrupted for %s", this.f369917v), new Throwable[0]);
        if (((g0) this.f369913r).f(this.f369903e) == null) {
            f(false);
        } else {
            f(!r0.h());
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0219  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 699
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u5.a0.run():void");
    }
}
