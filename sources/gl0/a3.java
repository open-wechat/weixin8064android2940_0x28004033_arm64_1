package gl0;

import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.repairer.config.matrix.RepairerConfigProcLife;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class a3 {

    /* renamed from: f */
    public static Boolean f254077f;

    /* renamed from: a */
    public t2 f254080a;

    /* renamed from: b */
    public int f254081b;

    /* renamed from: c */
    public final oh5.g f254082c = oh5.h.b(oh5.i.f319903d, new y2(this));

    /* renamed from: d */
    public static final w1 f254075d = new w1(null);

    /* renamed from: e */
    public static final oh5.g f254076e = oh5.h.b(oh5.i.f319903d, v1.f254237d);

    /* renamed from: g */
    public static final oh5.g f254078g = oh5.h.a(u1.f254233d);

    /* renamed from: h */
    public static final oh5.g f254079h = oh5.h.a(t1.f254222d);

    public a3(kotlin.jvm.internal.i iVar) {
    }

    public static final boolean a(a3 a3Var) {
        return a3Var.g() && kotlin.jvm.internal.o.b(String.valueOf(v55.c1.f378898a.g(new RepairerConfigProcLife())), "3357");
    }

    public static final t2 b(a3 a3Var, int i16) {
        t2 t2Var;
        a3Var.getClass();
        synchronized (f254075d.a()) {
            t2 t2Var2 = a3Var.f254080a;
            if (t2Var2 != null) {
                String reason = "recycling-" + i16;
                kotlin.jvm.internal.o.g(reason, "reason");
                t2Var2.f254228e = "interrupt: ".concat(reason);
            }
            a3Var.f254080a = null;
            t2Var = new t2(i16);
            a3Var.f254080a = t2Var;
            t2Var.b();
        }
        return t2Var;
    }

    public static final void c(a3 a3Var) {
        a3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#resetRecyclingStats", null);
        if (com.tencent.mm.sdk.platformtools.a3.f181967h) {
            ((r4) ((lf3.h) bv4.n0.c(lf3.h.class))).getClass();
            p1.f254161d.a().k(false);
        }
    }

    public final void d(String reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "#cancelAllRecycleTasks", null);
        t2 t2Var = this.f254080a;
        if (t2Var != null) {
            t2Var.f254228e = "interrupt: ".concat(reason);
        }
        for (q3 q3Var : r3.f254195a) {
            if (q3Var.f254189f) {
                q3Var.h();
            }
        }
    }

    public final int e() {
        int i16;
        if (k() && nl.k.j(nl.k.D, null, 1, null) && (i16 = i()) > 0) {
            return i16;
        }
        return -1;
    }

    public final int f() {
        Object objValueOf;
        if (!k() || !nl.k.j(nl.k.F, null, 1, null)) {
            return -1;
        }
        if (nl.o.a()) {
            objValueOf = 4;
        } else {
            Long lH = wk5.h0.h(nl.k.G.f312591e);
            objValueOf = Long.valueOf(lH != null ? lH.longValue() : 0L);
        }
        long jK = nl.k.G.k(objValueOf.toString());
        if (jK >= 0) {
            return (int) jK;
        }
        return -1;
    }

    public final boolean g() {
        return v9.f182561c && com.tencent.mm.sdk.platformtools.m2.g() <= 1;
    }

    public final int h() {
        if (com.tencent.mm.sdk.platformtools.r4.G().getInt("battery-accproclife-lastpid-recycle", -1) == -1) {
            return -1;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            t tVar = t0.f254211j;
            return t0.f254212k.j();
        }
        p1 p1VarA = p1.f254161d.a();
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        if (!p1VarA.j(PROCESS_MAIN)) {
            return com.tencent.mm.sdk.platformtools.r4.G().getInt("battery-accproclife-lastpid-" + yh.i.h(PROCESS_MAIN), 0);
        }
        IPCInteger iPCInteger = (IPCInteger) com.tencent.mm.ipcinvoker.d0.f(PROCESS_MAIN, new IPCVoid(), a1.class);
        if (iPCInteger != null) {
            return iPCInteger.f64404d;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "ipcGetLastMainPid failed", null);
        return -1;
    }

    public final int i() {
        int iG = v55.c1.f378898a.g(new RepairerConfigProcLife());
        if (iG > 0) {
            return iG;
        }
        com.tencent.mm.booter.s sVar = ((vg0.c) rg0.j1.p().a()).f381494g;
        Integer numC = sVar != null ? sVar.c(".com.tencent.mm.debug.bg_recycle_minute") : null;
        return (numC == null || numC.intValue() <= 0) ? iG : numC.intValue();
    }

    public final boolean j() {
        if (eo.e0.f222290b == null) {
            eo.e0.f222290b = eo.e0.f222289a.contains("google") ? Boolean.TRUE : Boolean.FALSE;
        }
        if (eo.e0.f222290b.booleanValue() || eo.e0.g()) {
            return false;
        }
        if (eo.e0.f222292d == null) {
            eo.e0.f222292d = eo.e0.f222289a.contains("sony") ? Boolean.TRUE : Boolean.FALSE;
        }
        return !eo.e0.f222292d.booleanValue();
    }

    public final boolean k() {
        return !((Boolean) ((oh5.n) f254078g).getValue()).booleanValue() && com.tencent.mm.sdk.platformtools.r4.G().getBoolean("battery-accproclife-recycle-enable", ((Boolean) ((oh5.n) f254079h).getValue()).booleanValue());
    }

    public final boolean l() {
        String strM = vn.w0.m();
        Locale ENGLISH = Locale.ENGLISH;
        kotlin.jvm.internal.o.f(ENGLISH, "ENGLISH");
        String upperCase = strM.toUpperCase(ENGLISH);
        kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
        nl.k kVar = nl.k.K;
        String defVal = kVar.f312591e;
        kVar.getClass();
        kotlin.jvm.internal.o.g(defVal, "defVal");
        String strA = kVar.a(kVar.f312590d, defVal);
        if (strA == null) {
            strA = "";
        }
        return !wk5.n0.b0(strA, new String[]{";"}, false, 0, 6, null).contains(upperCase);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m() {
        /*
            r6 = this;
            boolean r0 = r6.k()
            r1 = 1
            if (r0 != 0) goto L11
            gl0.y1 r0 = gl0.z1.f254251c
            java.lang.String r2 = "MicroMsg.proc.Recycler"
            java.lang.String r3 = "supported NO: disabled"
            r0.a(r2, r3)
            goto L66
        L11:
            gl0.h1 r0 = gl0.p1.f254161d
            gl0.p1 r0 = r0.a()
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            r0.getClass()
            boolean r0 = com.tencent.mm.booter.o.f(r2)
            if (r0 != 0) goto L31
            gl0.y1 r0 = gl0.z1.f254251c
            java.lang.String r2 = "MicroMsg.proc.Recycler"
            java.lang.String r3 = "supported NO: ignoreBattOpt=false"
            r0.a(r2, r3)
            goto L66
        L31:
            boolean r0 = r6.g()
            if (r0 == 0) goto L41
            gl0.y1 r0 = gl0.z1.f254251c
            java.lang.String r2 = "MicroMsg.proc.Recycler"
            java.lang.String r3 = "supported YES: hasDebugger"
            r0.a(r2, r3)
            goto L68
        L41:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r0 < r2) goto L57
            boolean r0 = r6.j()
            if (r0 != 0) goto L57
            gl0.y1 r0 = gl0.z1.f254251c
            java.lang.String r2 = "MicroMsg.proc.Recycler"
            java.lang.String r3 = "supported NO: forced splash logo"
            r0.a(r2, r3)
            goto L66
        L57:
            boolean r0 = r6.l()
            if (r0 != 0) goto L68
            gl0.y1 r0 = gl0.z1.f254251c
            java.lang.String r2 = "MicroMsg.proc.Recycler"
            java.lang.String r3 = "supported NO: ban model"
            r0.a(r2, r3)
        L66:
            r0 = 0
            goto L69
        L68:
            r0 = r1
        L69:
            gl0.y1 r2 = gl0.z1.f254251c
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            java.lang.Boolean r3 = gl0.a3.f254077f
            boolean r2 = kotlin.jvm.internal.o.b(r2, r3)
            r1 = r1 ^ r2
            oh5.g r2 = gl0.z1.f254252d
            java.lang.Object r3 = r2.getValue()
            java.util.List r3 = (java.util.List) r3
            monitor-enter(r3)
            if (r1 == 0) goto La0
            java.lang.Object r1 = r2.getValue()     // Catch: java.lang.Throwable -> Lb5
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> Lb5
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lb5
        L8b:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> Lb5
            if (r2 == 0) goto La0
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> Lb5
            gl0.z1 r2 = (gl0.z1) r2     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r4 = r2.f254253a     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r2 = r2.f254254b     // Catch: java.lang.Throwable -> Lb5
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r5)     // Catch: java.lang.Throwable -> Lb5
            goto L8b
        La0:
            gl0.y1 r1 = gl0.z1.f254251c     // Catch: java.lang.Throwable -> Lb5
            oh5.g r1 = gl0.z1.f254252d     // Catch: java.lang.Throwable -> Lb5
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> Lb5
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> Lb5
            r1.clear()     // Catch: java.lang.Throwable -> Lb5
            monitor-exit(r3)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            gl0.a3.f254077f = r1
            return r0
        Lb5:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gl0.a3.m():boolean");
    }

    public final int n() {
        return !nl.k.j(nl.k.M, null, 1, null) ? 2 : 4;
    }

    public final boolean o() {
        int i16 = com.tencent.mm.sdk.platformtools.r4.G().getInt("battery-accproclife-lastpid-recycle", -1);
        int iH = h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "lastPid=" + iH + ", lastRecycledPid=" + i16, null);
        return i16 != -1 && i16 == iH;
    }

    public final boolean p() {
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: not-main", null);
            return false;
        }
        if (!m()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: not-support", null);
            return false;
        }
        if (AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            return true;
        }
        if (pg.d.c()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: fg", null);
            return false;
        }
        if (com.tencent.mm.app.x.INSTANCE.f51246n) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: fg-legacy", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort skip: matrix-fg but legacy-bg", null);
        return true;
    }

    public final void q(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", text, null);
        if (((Boolean) this.f254082c.getValue()).booleanValue()) {
            ((rd5.t0) rd5.t0.f344539d).B(new z2(text));
        }
    }
}
