package com.tencent.mm.plugin.performance.diagnostic;

import android.text.TextUtils;
import com.tencent.matrix.hook.HookManager;
import com.tencent.matrix.hook.pthread.PthreadHook;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.app.a4;
import com.tencent.mm.app.z;
import com.tencent.mm.app.z3;
import com.tencent.mm.plugin.expansions.i0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import rd5.t0;

/* loaded from: classes11.dex */
public abstract class d implements ke3.c, x, z3 {

    /* renamed from: e */
    public static final String f144111e = "MicroMsg.BaseHookLogic" + p();

    /* renamed from: f */
    public static g f144112f = null;

    /* renamed from: d */
    public final i f144113d;

    public d() {
        y.f144152e.a(j(), this);
        a4.a(this);
        ((List) MMCrashReportContents.R.c(true)).add(new Callable() { // from class: com.tencent.mm.plugin.performance.diagnostic.d$$a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f144114d.i();
            }
        });
        MMBugReportContents.f50583l.f50740m.f(new Callable() { // from class: com.tencent.mm.plugin.performance.diagnostic.d$$b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f144115d.i();
            }
        });
        this.f144113d = new i(this);
    }

    public static String p() {
        String str = z.f51272c;
        if (a3.q()) {
            return "_MM_";
        }
        if (a3.v()) {
            return "_tools_";
        }
        if (str.contains(":appbrand0")) {
            return "_appbrand0_";
        }
        if (str.contains(":appbrand1")) {
            return "_appbrand1_";
        }
        if (str.contains(":appbrand2")) {
            return "_appbrand2_";
        }
        if (str.contains(":appbrand3")) {
            return "_appbrand3_";
        }
        if (str.contains(":appbrand4")) {
            return "_appbrand4_";
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit == null || strArrSplit.length < 2) {
            return "_others_";
        }
        return "_" + strArrSplit[1] + "_";
    }

    public static void t(eh.b... bVarArr) {
        HookManager hookManager = HookManager.f34045e;
        boolean z16 = true;
        for (eh.b bVar : bVarArr) {
            if (bVar != null) {
                z16 = false;
            }
            hookManager.a(bVar);
        }
        if (z16) {
            return;
        }
        g gVar = f144112f;
        if (gVar != null) {
            try {
                a.b(true);
            } catch (Throwable th6) {
                m2.n("MicroMsg.BacktraceLogic", th6, "", new Object[0]);
            }
        }
        hookManager.b();
        if (gVar == null || !a.f144108c) {
            return;
        }
        PthreadHook.f34090h.e(true);
    }

    @Override // com.tencent.mm.app.z3
    public void a(Thread thread, String str, Throwable th6) {
        l();
    }

    @Override // ke3.c
    public final String b() {
        return ".cmd.diagnostic." + j();
    }

    @Override // ke3.c
    public final void c(Map map) {
        m2.e(f144111e, "[%s] onReceiveCmd", j());
        String str = (String) map.get(h().f144120b);
        if (TextUtils.isEmpty(str) || "PUSH".equalsIgnoreCase(str)) {
            n(map, j.PUSH);
            return;
        }
        if (!h().e() && "AUTO".equalsIgnoreCase(str)) {
            o(map, j.AUTO);
        } else {
            if (h().e() || !"EXPT".equalsIgnoreCase(str)) {
                return;
            }
            o(map, j.EXPT);
        }
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
        l();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final eh.b f() {
        /*
            r12 = this;
            java.lang.String r0 = r12.j()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "[%s] boot"
            java.lang.String r2 = com.tencent.mm.plugin.performance.diagnostic.d.f144111e
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r0)
            boolean r0 = r12.g()
            r1 = 1
            r3 = 0
            if (r0 == 0) goto Le1
            com.tencent.mm.plugin.performance.diagnostic.f r0 = r12.h()
            boolean r0 = r0.e()
            if (r0 == 0) goto Le1
            com.tencent.mm.plugin.performance.diagnostic.f r0 = r12.h()
            boolean r0 = r0.b()
            if (r0 == 0) goto Le1
            com.tencent.mm.plugin.performance.diagnostic.f r0 = r12.h()
            com.tencent.mm.sdk.platformtools.r4 r4 = r0.f144119a
            java.lang.String r0 = r0.f144122d
            int r0 = r4.n(r0, r3)
            long r4 = (long) r0
            r6 = 3600000(0x36ee80, double:1.7786363E-317)
            long r4 = r4 * r6
            com.tencent.mm.plugin.performance.diagnostic.f r0 = r12.h()
            java.lang.String r6 = r0.f144123e
            com.tencent.mm.sdk.platformtools.r4 r0 = r0.f144119a
            r7 = 0
            long r9 = r0.p(r6, r7)
            java.lang.String r0 = r12.j()
            java.lang.Long r6 = java.lang.Long.valueOf(r4)
            java.lang.String r11 = je3.d.f(r9)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r6, r11}
            java.lang.String r6 = "[%s] hook duration = %s, hook begin time = %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r0)
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r0 >= 0) goto L84
            long r4 = java.lang.System.currentTimeMillis()
            com.tencent.mm.plugin.performance.diagnostic.f r0 = r12.h()
            com.tencent.mm.sdk.platformtools.r4 r6 = r0.f144119a
            java.lang.String r0 = r0.f144123e
            r6.y(r0, r4)
            java.lang.String r0 = r12.j()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r4}
            java.lang.String r4 = "[%s] update hookBeginTime = %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r0)
            goto L9f
        L84:
            com.tencent.mm.plugin.performance.diagnostic.f r0 = r12.h()
            java.lang.String r6 = r0.f144126h
            r7 = -1
            com.tencent.mm.sdk.platformtools.r4 r0 = r0.f144119a
            int r0 = r0.n(r6, r7)
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r9
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 > 0) goto La1
            int r8 = com.tencent.mm.sdk.platformtools.z.f182623h
            if (r0 == r8) goto L9f
            goto La1
        L9f:
            r0 = r1
            goto Lcc
        La1:
            com.tencent.mm.plugin.performance.diagnostic.f r8 = r12.h()
            java.lang.String r9 = r8.f144121c
            com.tencent.mm.sdk.platformtools.r4 r8 = r8.f144119a
            r8.C(r9, r3)
            java.lang.String r8 = r12.j()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r5 = com.tencent.mm.sdk.platformtools.z.f182623h
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r8, r6, r4, r0, r5}
            java.lang.String r4 = "[%s] time out, disable hook: (%s > %s || 0x%x != 0x%x)"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r0)
            r0 = r3
        Lcc:
            if (r0 == 0) goto Le1
            byte[] r0 = com.tencent.mm.plugin.expansions.i0.f94206a
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            eh.b r0 = r12.q()
            if (r0 == 0) goto Le2
            r12.r()
            com.tencent.mm.plugin.performance.diagnostic.i r4 = r12.f144113d
            r4.a()
            goto Le2
        Le1:
            r0 = 0
        Le2:
            r4 = 2
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = r12.j()
            r4[r3] = r5
            if (r0 == 0) goto Lee
            r3 = r1
        Lee:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r4[r1] = r3
            java.lang.String r1 = "[%s] boot enable=%s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.performance.diagnostic.d.f():eh.b");
    }

    public final boolean g() {
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        f fVarH = h();
        if (i16 != fVarH.f144119a.n(fVarH.f144126h, -1)) {
            f fVarH2 = h();
            fVarH2.f144119a.x(fVarH2.f144127i, 0);
        }
        f fVarH3 = h();
        boolean z16 = fVarH3.f144119a.n(fVarH3.f144127i, 0) >= 3 && !vs4.c.a();
        if (z16) {
            m2.e(f144111e, "[%s] crash too many times, disable hook", j());
            f fVarH4 = h();
            fVarH4.f144119a.C(fVarH4.f144121c, false);
        }
        return !z16;
    }

    public abstract f h();

    public final String i() {
        Object[] objArr = {j()};
        String str = f144111e;
        m2.e(str, "[%s] crash happened", objArr);
        boolean zE = h().e();
        f fVarH = h();
        int iN = fVarH.f144119a.n(fVarH.f144127i, 0);
        StringBuilder sb6 = new StringBuilder(j());
        sb6.append(":\nenable=");
        sb6.append(zE);
        if (zE) {
            try {
                s(true);
            } catch (Throwable th6) {
                m2.n(str, th6, "error onCrash", new Object[0]);
            }
            String strK = k();
            sb6.append(",");
            sb6.append(strK);
            sb6.append(",begin:");
            f fVarH2 = h();
            sb6.append(je3.d.f(fVarH2.f144119a.p(fVarH2.f144123e, 0L)));
            sb6.append(",crash times:");
            iN++;
            sb6.append(iN);
            f fVarH3 = h();
            fVarH3.f144119a.x(fVarH3.f144127i, iN);
        }
        if (zE && iN >= 3) {
            f fVarH4 = h();
            fVarH4.f144119a.C(fVarH4.f144121c, false);
            m2.e(str, "[%s] crash happens 3 times, disable hook: %s", j(), j());
            ql3.f.INSTANCE.t(1376L, 1L, 1L);
        }
        return sb6.toString();
    }

    public abstract String j();

    public abstract String k();

    public final void l() {
        Object[] objArr = {j()};
        String str = f144111e;
        m2.e(str, "[%s] crash happened", objArr);
        boolean zE = h().e();
        f fVarH = h();
        int iN = fVarH.f144119a.n(fVarH.f144127i, 0);
        if (zE) {
            try {
                s(true);
            } catch (Throwable th6) {
                m2.n(str, th6, "error onCrash", new Object[0]);
            }
            f fVarH2 = h();
            iN++;
            fVarH2.f144119a.x(fVarH2.f144127i, iN);
        }
        if (!zE || iN < 3) {
            return;
        }
        f fVarH3 = h();
        fVarH3.f144119a.C(fVarH3.f144121c, false);
        m2.e(str, "[%s] crash happens 3 times, disable hook: %s", j(), j());
        ql3.f.INSTANCE.t(1376L, 1L, 1L);
    }

    public abstract void m(j jVar);

    public final void n(Map map, j jVar) {
        Object[] objArr = {j(), map};
        String str = f144111e;
        m2.j(str, "[%s] processCmd: [%s]", objArr);
        boolean zE = h().e();
        h().a(map);
        boolean zE2 = h().e();
        boolean zB = h().b();
        m2.j(str, "alreadyEnabled=" + zE + ", enableHook=" + zE2 + ", filterProcess=" + zB, null);
        if (!zE && zE2 && zB) {
            byte[] bArr = i0.f94206a;
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.j(str, "[%s] hook immediately", j());
            try {
                t(q());
                m(jVar);
                r();
                this.f144113d.a();
            } catch (Throwable th6) {
                m2.n(str, th6, "[%s] do hook error", j());
            }
        }
    }

    public final void o(Map map, j jVar) {
        if (g()) {
            n(map, jVar);
            return;
        }
        m2.e(f144111e, "[%s] crash too many times, disable the hook", j());
        f fVarH = h();
        fVarH.f144119a.C(fVarH.f144121c, false);
    }

    public abstract eh.b q();

    public final void r() {
        StringBuilder sb6 = new StringBuilder();
        String str = f144111e;
        sb6.append(str);
        sb6.append("-repeat");
        String string = sb6.toString();
        long jC = h().c();
        ((t0) t0.f344539d).A(string);
        if (jC < 0) {
            m2.j(str, "[%s] dump cycle is negative. just disable repeating dump", j());
            return;
        }
        ((t0) t0.f344539d).k(new e(this, jC, string), jC, string);
    }

    public abstract void s(boolean z16);
}
