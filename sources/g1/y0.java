package g1;

import android.view.ActionMode;
import androidx.compose.ui.platform.c4;
import androidx.compose.ui.platform.e4;
import androidx.compose.ui.platform.q1;
import f1.c5;
import f1.d5;
import f1.h5;
import f1.l3;
import f1.u1;
import f1.v1;
import j1.p4;
import j1.r4;
import j1.u2;
import w2.n1;

/* loaded from: classes12.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final h5 f234895a;

    /* renamed from: d, reason: collision with root package name */
    public c5 f234898d;

    /* renamed from: f, reason: collision with root package name */
    public q1 f234900f;

    /* renamed from: g, reason: collision with root package name */
    public c4 f234901g;

    /* renamed from: h, reason: collision with root package name */
    public g2.a f234902h;

    /* renamed from: i, reason: collision with root package name */
    public y1.d0 f234903i;

    /* renamed from: k, reason: collision with root package name */
    public long f234905k;

    /* renamed from: l, reason: collision with root package name */
    public Integer f234906l;

    /* renamed from: m, reason: collision with root package name */
    public long f234907m;

    /* renamed from: n, reason: collision with root package name */
    public final u2 f234908n;

    /* renamed from: o, reason: collision with root package name */
    public final u2 f234909o;

    /* renamed from: p, reason: collision with root package name */
    public c3.e0 f234910p;

    /* renamed from: q, reason: collision with root package name */
    public final l3 f234911q;

    /* renamed from: b, reason: collision with root package name */
    public c3.v f234896b = c3.u.f19337a;

    /* renamed from: c, reason: collision with root package name */
    public di5.l f234897c = s0.f234880d;

    /* renamed from: e, reason: collision with root package name */
    public final u2 f234899e = r4.c(new c3.e0((String) null, 0, (w2.m1) null, 7, (kotlin.jvm.internal.i) null), null, 2, null);

    /* renamed from: j, reason: collision with root package name */
    public final u2 f234904j = r4.c(Boolean.TRUE, null, 2, null);

    public y0(h5 h5Var) {
        this.f234895a = h5Var;
        long j16 = z1.e.f441007b;
        this.f234905k = j16;
        this.f234907m = j16;
        this.f234908n = r4.c(null, null, 2, null);
        this.f234909o = r4.c(null, null, 2, null);
        this.f234910p = new c3.e0((String) null, 0L, (w2.m1) null, 7, (kotlin.jvm.internal.i) null);
        this.f234911q = new x0(this);
    }

    public static final void a(y0 y0Var, z1.e eVar) {
        ((p4) y0Var.f234909o).setValue(eVar);
    }

    public static final void b(y0 y0Var, u1 u1Var) {
        ((p4) y0Var.f234908n).setValue(u1Var);
    }

    public static final void c(y0 y0Var, c3.e0 e0Var, int i16, int i17, boolean z16, v adjustment) {
        long jA;
        d5 d5Var;
        c3.v vVar = y0Var.f234896b;
        long j16 = e0Var.f19283b;
        int i18 = w2.m1.f388579c;
        ((c3.t) vVar).getClass();
        c3.v vVar2 = y0Var.f234896b;
        long j17 = e0Var.f19283b;
        int iC = w2.m1.c(j17);
        ((c3.t) vVar2).getClass();
        long jA2 = n1.a((int) (j16 >> 32), iC);
        c5 c5Var = y0Var.f234898d;
        w2.k1 k1Var = (c5Var == null || (d5Var = c5Var.f224979g) == null) ? null : d5Var.f225005a;
        w2.m1 m1Var = w2.m1.b(jA2) ? null : new w2.m1(jA2);
        kotlin.jvm.internal.o.g(adjustment, "adjustment");
        if (k1Var != null) {
            jA = n1.a(i16, i17);
            if (m1Var != null || !kotlin.jvm.internal.o.b(adjustment, u.f234883b)) {
                jA = adjustment.a(k1Var, jA, -1, z16, m1Var);
            }
        } else {
            jA = n1.a(0, 0);
        }
        ((c3.t) y0Var.f234896b).getClass();
        c3.v vVar3 = y0Var.f234896b;
        int iC2 = w2.m1.c(jA);
        ((c3.t) vVar3).getClass();
        long jA3 = n1.a((int) (jA >> 32), iC2);
        if (w2.m1.a(jA3, j17)) {
            return;
        }
        g2.a aVar = y0Var.f234902h;
        if (aVar != null) {
            ((g2.b) aVar).a(9);
        }
        y0Var.f234897c.invoke(y0Var.e(e0Var.f19282a, jA3));
        c5 c5Var2 = y0Var.f234898d;
        if (c5Var2 != null) {
            ((p4) c5Var2.f224982j).setValue(Boolean.valueOf(c1.b(y0Var, true)));
        }
        c5 c5Var3 = y0Var.f234898d;
        if (c5Var3 == null) {
            return;
        }
        ((p4) c5Var3.f224983k).setValue(Boolean.valueOf(c1.b(y0Var, false)));
    }

    public final void d(boolean z16) {
        if (w2.m1.b(j().f19283b)) {
            return;
        }
        q1 q1Var = this.f234900f;
        if (q1Var != null) {
            ((androidx.compose.ui.platform.l) q1Var).b(c3.f0.a(j()));
        }
        if (z16) {
            int iE = w2.m1.e(j().f19283b);
            this.f234897c.invoke(e(j().f19282a, n1.a(iE, iE)));
            m(v1.None);
        }
    }

    public final c3.e0 e(w2.d dVar, long j16) {
        return new c3.e0(dVar, j16, (w2.m1) null, 4, (kotlin.jvm.internal.i) null);
    }

    public final void f() {
        if (w2.m1.b(j().f19283b)) {
            return;
        }
        q1 q1Var = this.f234900f;
        if (q1Var != null) {
            ((androidx.compose.ui.platform.l) q1Var).b(c3.f0.a(j()));
        }
        w2.d dVarA = c3.f0.c(j(), j().f19282a.f388478d.length()).a(c3.f0.b(j(), j().f19282a.f388478d.length()));
        int iF = w2.m1.f(j().f19283b);
        this.f234897c.invoke(e(dVarA, n1.a(iF, iF)));
        m(v1.None);
        h5 h5Var = this.f234895a;
        if (h5Var != null) {
            h5Var.f225064f = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(z1.e r10) {
        /*
            r9 = this;
            c3.e0 r0 = r9.j()
            long r0 = r0.f19283b
            boolean r0 = w2.m1.b(r0)
            r1 = 1
            if (r0 != 0) goto L46
            f1.c5 r0 = r9.f234898d
            if (r0 == 0) goto L14
            f1.d5 r0 = r0.f224979g
            goto L15
        L14:
            r0 = 0
        L15:
            if (r10 == 0) goto L27
            if (r0 == 0) goto L27
            c3.v r2 = r9.f234896b
            long r3 = r10.f441011a
            int r0 = r0.b(r3, r1)
            c3.t r2 = (c3.t) r2
            r2.getClass()
            goto L31
        L27:
            c3.e0 r0 = r9.j()
            long r2 = r0.f19283b
            int r0 = w2.m1.e(r2)
        L31:
            c3.e0 r2 = r9.j()
            r3 = 0
            long r4 = w2.n1.a(r0, r0)
            r6 = 0
            r7 = 5
            r8 = 0
            c3.e0 r0 = c3.e0.a(r2, r3, r4, r6, r7, r8)
            di5.l r2 = r9.f234897c
            r2.invoke(r0)
        L46:
            if (r10 == 0) goto L5d
            c3.e0 r10 = r9.j()
            w2.d r10 = r10.f19282a
            java.lang.String r10 = r10.f388478d
            int r10 = r10.length()
            if (r10 <= 0) goto L57
            goto L58
        L57:
            r1 = 0
        L58:
            if (r1 == 0) goto L5d
            f1.v1 r10 = f1.v1.Cursor
            goto L5f
        L5d:
            f1.v1 r10 = f1.v1.None
        L5f:
            r9.m(r10)
            r9.k()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.y0.g(z1.e):void");
    }

    public final void h() {
        y1.d0 d0Var;
        c5 c5Var = this.f234898d;
        boolean z16 = false;
        if (c5Var != null && !c5Var.b()) {
            z16 = true;
        }
        if (z16 && (d0Var = this.f234903i) != null) {
            d0Var.a();
        }
        this.f234910p = j();
        c5 c5Var2 = this.f234898d;
        if (c5Var2 != null) {
            c5Var2.f224981i = true;
        }
        m(v1.Selection);
    }

    public final long i(boolean z16) {
        int iC;
        c3.e0 e0VarJ = j();
        if (z16) {
            long j16 = e0VarJ.f19283b;
            int i16 = w2.m1.f388579c;
            iC = (int) (j16 >> 32);
        } else {
            iC = w2.m1.c(e0VarJ.f19283b);
        }
        c5 c5Var = this.f234898d;
        d5 d5Var = c5Var != null ? c5Var.f224979g : null;
        kotlin.jvm.internal.o.d(d5Var);
        ((c3.t) this.f234896b).getClass();
        boolean zG = w2.m1.g(j().f19283b);
        w2.k1 textLayoutResult = d5Var.f225005a;
        kotlin.jvm.internal.o.g(textLayoutResult, "textLayoutResult");
        return z1.f.a(m1.a(textLayoutResult, iC, z16, zG), textLayoutResult.d(textLayoutResult.f(iC)));
    }

    public final c3.e0 j() {
        return (c3.e0) this.f234899e.getValue();
    }

    public final void k() {
        c4 c4Var = this.f234901g;
        if ((c4Var != null ? ((androidx.compose.ui.platform.c1) c4Var).f6212d : null) != e4.Shown || c4Var == null) {
            return;
        }
        androidx.compose.ui.platform.c1 c1Var = (androidx.compose.ui.platform.c1) c4Var;
        c1Var.f6212d = e4.Hidden;
        ActionMode actionMode = c1Var.f6210b;
        if (actionMode != null) {
            actionMode.finish();
        }
        c1Var.f6210b = null;
    }

    public final void l() {
        w2.d dVarA;
        q1 q1Var = this.f234900f;
        if (q1Var == null || (dVarA = ((androidx.compose.ui.platform.l) q1Var).a()) == null) {
            return;
        }
        w2.d dVarA2 = c3.f0.c(j(), j().f19282a.f388478d.length()).a(dVarA).a(c3.f0.b(j(), j().f19282a.f388478d.length()));
        int iF = w2.m1.f(j().f19283b) + dVarA.length();
        this.f234897c.invoke(e(dVarA2, n1.a(iF, iF)));
        m(v1.None);
        h5 h5Var = this.f234895a;
        if (h5Var != null) {
            h5Var.f225064f = true;
        }
    }

    public final void m(v1 v1Var) {
        c5 c5Var = this.f234898d;
        if (c5Var != null) {
            kotlin.jvm.internal.o.g(v1Var, "<set-?>");
            ((p4) c5Var.f224980h).setValue(v1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n() {
        /*
            Method dump skipped, instructions count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.y0.n():void");
    }
}
