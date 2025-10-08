package q2;

import android.content.Context;
import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.t4;
import androidx.compose.ui.platform.v2;
import androidx.compose.ui.platform.v3;
import androidx.compose.ui.platform.v4;
import androidx.compose.ui.platform.w4;
import androidx.compose.ui.platform.z4;
import java.lang.ref.Reference;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public abstract class c1 extends o2.m1 implements o2.q0, o2.z, s1, di5.l {
    public static final a2.x0 C = new a2.x0();
    public static final v0 D = new r0();
    public static final v0 E = new s0();
    public boolean A;
    public o1 B;

    /* renamed from: h */
    public final w f332354h;

    /* renamed from: i */
    public c1 f332355i;

    /* renamed from: m */
    public boolean f332356m;

    /* renamed from: n */
    public di5.l f332357n;

    /* renamed from: o */
    public i3.f f332358o;

    /* renamed from: p */
    public i3.s f332359p;

    /* renamed from: q */
    public float f332360q;

    /* renamed from: r */
    public boolean f332361r;

    /* renamed from: s */
    public o2.t0 f332362s;

    /* renamed from: t */
    public Map f332363t;

    /* renamed from: u */
    public long f332364u;

    /* renamed from: v */
    public float f332365v;

    /* renamed from: w */
    public boolean f332366w;

    /* renamed from: x */
    public z1.d f332367x;

    /* renamed from: y */
    public final p0[] f332368y;

    /* renamed from: z */
    public final di5.a f332369z;

    public c1(w layoutNode) {
        kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
        this.f332354h = layoutNode;
        this.f332358o = layoutNode.f332497v;
        this.f332359p = layoutNode.f332499x;
        this.f332360q = 0.8f;
        int i16 = i3.m.f266506c;
        this.f332364u = i3.m.f266505b;
        this.f332368y = new p0[6];
        this.f332369z = new y0(this);
    }

    public long A0(long j16) {
        o1 o1Var = this.B;
        if (o1Var != null) {
            j16 = o1Var.d(j16, false);
        }
        long j17 = this.f332364u;
        float fC = z1.e.c(j16);
        int i16 = i3.m.f266506c;
        return z1.f.a(fC + ((int) (j17 >> 32)), z1.e.d(j16) + i3.m.b(j17));
    }

    public final void B0() {
        c1 c1Var;
        w wVar;
        a2.x0 x0Var;
        o1 o1Var = this.B;
        a2.x0 x0Var2 = C;
        w wVar2 = this.f332354h;
        if (o1Var != null) {
            di5.l lVar = this.f332357n;
            if (lVar == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            x0Var2.f753d = 1.0f;
            x0Var2.f754e = 1.0f;
            x0Var2.f755f = 1.0f;
            x0Var2.f756g = 0.0f;
            x0Var2.f757h = 0.0f;
            x0Var2.f758i = 0.0f;
            long j16 = a2.f0.f711a;
            x0Var2.f759m = j16;
            x0Var2.f760n = j16;
            x0Var2.f761o = 0.0f;
            x0Var2.f762p = 0.0f;
            x0Var2.f763q = 0.0f;
            x0Var2.f764r = 8.0f;
            x0Var2.f765s = a2.i1.f730b;
            x0Var2.f766t = a2.v0.f747a;
            x0Var2.f767u = false;
            i3.f fVar = wVar2.f332497v;
            kotlin.jvm.internal.o.g(fVar, "<set-?>");
            x0Var2.f768v = fVar;
            q0.a(wVar2).getSnapshotObserver().a(this, u0.f332470d, new b1(lVar));
            wVar = wVar2;
            o1Var.i(x0Var2.f753d, x0Var2.f754e, x0Var2.f755f, x0Var2.f756g, x0Var2.f757h, x0Var2.f758i, x0Var2.f761o, x0Var2.f762p, x0Var2.f763q, x0Var2.f764r, x0Var2.f765s, x0Var2.f766t, x0Var2.f767u, null, x0Var2.f759m, x0Var2.f760n, wVar.f332499x, wVar.f332497v);
            x0Var = x0Var2;
            c1Var = this;
            c1Var.f332356m = x0Var.f767u;
        } else {
            c1Var = this;
            wVar = wVar2;
            x0Var = x0Var2;
            if (!(c1Var.f332357n == null)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        c1Var.f332360q = x0Var.f755f;
        r1 r1Var = wVar.f332488m;
        if (r1Var != null) {
            ((AndroidComposeView) r1Var).m(wVar);
        }
    }

    public long C0(long j16) {
        if (!m0()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        o2.z zVarC = o2.a0.c(this);
        AndroidComposeView androidComposeView = (AndroidComposeView) q0.a(this.f332354h);
        androidComposeView.p();
        return p0(zVarC, z1.e.e(a2.j0.b(androidComposeView.P, j16), o2.a0.d(zVarC)));
    }

    public final void N(c1 c1Var, z1.d dVar, boolean z16) {
        if (c1Var == this) {
            return;
        }
        c1 c1Var2 = this.f332355i;
        if (c1Var2 != null) {
            c1Var2.N(c1Var, dVar, z16);
        }
        long j16 = this.f332364u;
        int i16 = i3.m.f266506c;
        float f16 = (int) (j16 >> 32);
        dVar.f441003a -= f16;
        dVar.f441005c -= f16;
        float fB = i3.m.b(j16);
        dVar.f441004b -= fB;
        dVar.f441006d -= fB;
        o1 o1Var = this.B;
        if (o1Var != null) {
            o1Var.c(dVar, true);
            if (this.f332356m && z16) {
                long j17 = this.f316014f;
                dVar.a(0.0f, 0.0f, (int) (j17 >> 32), i3.q.b(j17));
            }
        }
    }

    public final long O(c1 c1Var, long j16) {
        if (c1Var == this) {
            return j16;
        }
        c1 c1Var2 = this.f332355i;
        return (c1Var2 == null || kotlin.jvm.internal.o.b(c1Var, c1Var2)) ? a0(j16) : a0(c1Var2.O(c1Var, j16));
    }

    public abstract int P(o2.a aVar);

    public final long U(long j16) {
        return z1.l.a(Math.max(0.0f, (z1.k.d(j16) - x()) / 2.0f), Math.max(0.0f, (z1.k.b(j16) - w()) / 2.0f));
    }

    public void V() {
        for (p0 p0Var : this.f332368y) {
            for (; p0Var != null; p0Var = p0Var.f332455f) {
                p0Var.b();
            }
        }
        this.f332361r = false;
        s0(this.f332357n);
        w wVarN = this.f332354h.n();
        if (wVarN != null) {
            wVarN.u();
        }
    }

    public final float W(long j16, long j17) {
        if (x() >= z1.k.d(j17) && w() >= z1.k.b(j17)) {
            return Float.POSITIVE_INFINITY;
        }
        long jU = U(j17);
        float fD = z1.k.d(jU);
        float fB = z1.k.b(jU);
        float fC = z1.e.c(j16);
        float fMax = Math.max(0.0f, fC < 0.0f ? -fC : fC - x());
        float fD2 = z1.e.d(j16);
        long jA = z1.f.a(fMax, Math.max(0.0f, fD2 < 0.0f ? -fD2 : fD2 - w()));
        if ((fD > 0.0f || fB > 0.0f) && z1.e.c(jA) <= fD && z1.e.d(jA) <= fB) {
            return (z1.e.c(jA) * z1.e.c(jA)) + (z1.e.d(jA) * z1.e.d(jA));
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void X(a2.u canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        o1 o1Var = this.B;
        if (o1Var != null) {
            o1Var.a(canvas);
            return;
        }
        long j16 = this.f332364u;
        float f16 = (int) (j16 >> 32);
        float fB = i3.m.b(j16);
        canvas.g(f16, fB);
        o oVar = (o) this.f332368y[0];
        if (oVar == null) {
            v0(canvas);
        } else {
            oVar.c(canvas);
        }
        canvas.g(-f16, -fB);
    }

    public final void Y(a2.u canvas, a2.n0 paint) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
        long j16 = this.f316014f;
        canvas.m(new z1.g(0.5f, 0.5f, ((int) (j16 >> 32)) - 0.5f, i3.q.b(j16) - 0.5f), paint);
    }

    public final c1 Z(c1 other) {
        kotlin.jvm.internal.o.g(other, "other");
        w wVar = other.f332354h;
        w wVar2 = this.f332354h;
        if (wVar == wVar2) {
            c1 c1Var = wVar2.f332481J.f332439i;
            c1 c1Var2 = this;
            while (c1Var2 != c1Var && c1Var2 != other) {
                c1Var2 = c1Var2.f332355i;
                kotlin.jvm.internal.o.d(c1Var2);
            }
            return c1Var2 == other ? other : this;
        }
        w wVarN = wVar;
        while (wVarN.f332489n > wVar2.f332489n) {
            wVarN = wVarN.n();
            kotlin.jvm.internal.o.d(wVarN);
        }
        w wVarN2 = wVar2;
        while (wVarN2.f332489n > wVarN.f332489n) {
            wVarN2 = wVarN2.n();
            kotlin.jvm.internal.o.d(wVarN2);
        }
        while (wVarN != wVarN2) {
            wVarN = wVarN.n();
            wVarN2 = wVarN2.n();
            if (wVarN == null || wVarN2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        return wVarN2 == wVar2 ? this : wVarN == wVar ? other : wVarN.I;
    }

    public long a0(long j16) {
        long j17 = this.f332364u;
        float fC = z1.e.c(j16);
        int i16 = i3.m.f266506c;
        long jA = z1.f.a(fC - ((int) (j17 >> 32)), z1.e.d(j16) - i3.m.b(j17));
        o1 o1Var = this.B;
        return o1Var != null ? o1Var.d(jA, true) : jA;
    }

    public final o2.t0 b0() {
        o2.t0 t0Var = this.f332362s;
        if (t0Var != null) {
            return t0Var;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier".toString());
    }

    public abstract o2.w0 c0();

    public final long d0() {
        return this.f332358o.A(this.f332354h.f332500y.e());
    }

    @Override // o2.x0
    public final int e(o2.a alignmentLine) {
        int iP;
        kotlin.jvm.internal.o.g(alignmentLine, "alignmentLine");
        if ((this.f332362s != null) && (iP = P(alignmentLine)) != Integer.MIN_VALUE) {
            return iP + i3.m.b(q());
        }
        return Integer.MIN_VALUE;
    }

    public final Object e0(a2 a2Var) {
        if (a2Var != null) {
            return ((o2.j1) a2Var.f332454e).o(c0(), e0((a2) a2Var.f332455f));
        }
        c1 c1VarG0 = g0();
        if (c1VarG0 != null) {
            return c1VarG0.g();
        }
        return null;
    }

    public final o2.z f0() {
        if (m0()) {
            return this.f332354h.f332481J.f332439i.f332355i;
        }
        throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
    }

    @Override // o2.m1, o2.t
    public Object g() {
        return e0((a2) this.f332368y[3]);
    }

    public c1 g0() {
        return null;
    }

    public final void h0(p0 p0Var, v0 v0Var, long j16, s sVar, boolean z16, boolean z17) {
        if (p0Var == null) {
            k0(v0Var, j16, sVar, z16, z17);
            return;
        }
        Object objB = v0Var.b(p0Var);
        w0 w0Var = new w0(this, p0Var, v0Var, j16, sVar, z16, z17);
        sVar.getClass();
        sVar.e(objB, -1.0f, z17, w0Var);
    }

    public final void i0(p0 p0Var, v0 v0Var, long j16, s sVar, boolean z16, boolean z17, float f16) {
        if (p0Var == null) {
            k0(v0Var, j16, sVar, z16, z17);
        } else {
            sVar.e(v0Var.b(p0Var), f16, z17, new x0(this, p0Var, v0Var, j16, sVar, z16, z17, f16));
        }
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2.u canvas = (a2.u) obj;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        w wVar = this.f332354h;
        if (wVar.A) {
            q0.a(wVar).getSnapshotObserver().a(this, t0.f332468d, new z0(this, canvas));
            this.A = false;
        } else {
            this.A = true;
        }
        return oh5.f0.f319900a;
    }

    @Override // q2.s1
    public boolean isValid() {
        return this.B != null;
    }

    public final void j0(v0 hitTestSource, long j16, s hitTestResult, boolean z16, boolean z17) {
        o1 o1Var;
        kotlin.jvm.internal.o.g(hitTestSource, "hitTestSource");
        kotlin.jvm.internal.o.g(hitTestResult, "hitTestResult");
        p0 p0Var = this.f332368y[hitTestSource.a()];
        boolean z18 = true;
        if (!(z1.f.b(j16) && ((o1Var = this.B) == null || !this.f332356m || o1Var.f(j16)))) {
            if (z16) {
                float fW = W(j16, d0());
                if ((Float.isInfinite(fW) || Float.isNaN(fW)) ? false : true) {
                    if (hitTestResult.f332466f != ph5.c0.h(hitTestResult)) {
                        if (k.a(hitTestResult.d(), t.a(fW, false)) <= 0) {
                            z18 = false;
                        }
                    }
                    if (z18) {
                        i0(p0Var, hitTestSource, j16, hitTestResult, z16, false, fW);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (p0Var == null) {
            k0(hitTestSource, j16, hitTestResult, z16, z17);
            return;
        }
        float fC = z1.e.c(j16);
        float fD = z1.e.d(j16);
        if (fC >= 0.0f && fD >= 0.0f && fC < ((float) x()) && fD < ((float) w())) {
            h0(p0Var, hitTestSource, j16, hitTestResult, z16, z17);
            return;
        }
        float fW2 = !z16 ? Float.POSITIVE_INFINITY : W(j16, d0());
        if ((Float.isInfinite(fW2) || Float.isNaN(fW2)) ? false : true) {
            if (hitTestResult.f332466f != ph5.c0.h(hitTestResult)) {
                if (k.a(hitTestResult.d(), t.a(fW2, z17)) <= 0) {
                    z18 = false;
                }
            }
            if (z18) {
                i0(p0Var, hitTestSource, j16, hitTestResult, z16, z17, fW2);
                return;
            }
        }
        z0(p0Var, hitTestSource, j16, hitTestResult, z16, z17, fW2);
    }

    public void k0(v0 hitTestSource, long j16, s hitTestResult, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(hitTestSource, "hitTestSource");
        kotlin.jvm.internal.o.g(hitTestResult, "hitTestResult");
        c1 c1VarG0 = g0();
        if (c1VarG0 != null) {
            c1VarG0.j0(hitTestSource, c1VarG0.a0(j16), hitTestResult, z16, z17);
        }
    }

    public void l0() {
        o1 o1Var = this.B;
        if (o1Var != null) {
            o1Var.invalidate();
            return;
        }
        c1 c1Var = this.f332355i;
        if (c1Var != null) {
            c1Var.l0();
        }
    }

    public final boolean m0() {
        if (!this.f332361r || this.f332354h.x()) {
            return this.f332361r;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final boolean n0() {
        if (this.B != null && this.f332360q <= 0.0f) {
            return true;
        }
        c1 c1Var = this.f332355i;
        if (c1Var != null) {
            return c1Var.n0();
        }
        return false;
    }

    public z1.g o0(o2.z sourceCoordinates, boolean z16) {
        kotlin.jvm.internal.o.g(sourceCoordinates, "sourceCoordinates");
        if (!m0()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        c1 c1Var = (c1) sourceCoordinates;
        if (!c1Var.m0()) {
            throw new IllegalStateException(("LayoutCoordinates " + sourceCoordinates + " is not attached!").toString());
        }
        c1 c1Var2 = (c1) sourceCoordinates;
        c1 c1VarZ = Z(c1Var2);
        z1.d dVar = this.f332367x;
        if (dVar == null) {
            dVar = new z1.d(0.0f, 0.0f, 0.0f, 0.0f);
            this.f332367x = dVar;
        }
        dVar.f441003a = 0.0f;
        dVar.f441004b = 0.0f;
        long j16 = c1Var.f316014f;
        dVar.f441005c = (int) (j16 >> 32);
        dVar.f441006d = i3.q.b(j16);
        while (c1Var2 != c1VarZ) {
            c1Var2.w0(dVar, z16, false);
            if (dVar.b()) {
                return z1.g.f441012e;
            }
            c1Var2 = c1Var2.f332355i;
            kotlin.jvm.internal.o.d(c1Var2);
        }
        N(c1VarZ, dVar, z16);
        return new z1.g(dVar.f441003a, dVar.f441004b, dVar.f441005c, dVar.f441006d);
    }

    public long p0(o2.z sourceCoordinates, long j16) {
        kotlin.jvm.internal.o.g(sourceCoordinates, "sourceCoordinates");
        c1 c1Var = (c1) sourceCoordinates;
        c1 c1VarZ = Z(c1Var);
        while (c1Var != c1VarZ) {
            j16 = c1Var.A0(j16);
            c1Var = c1Var.f332355i;
            kotlin.jvm.internal.o.d(c1Var);
        }
        return O(c1VarZ, j16);
    }

    public long q0(long j16) {
        if (!m0()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        for (c1 c1Var = this; c1Var != null; c1Var = c1Var.f332355i) {
            j16 = c1Var.A0(j16);
        }
        return j16;
    }

    public long r0(long j16) {
        long jQ0 = q0(j16);
        AndroidComposeView androidComposeView = (AndroidComposeView) q0.a(this.f332354h);
        androidComposeView.p();
        return a2.j0.b(androidComposeView.N, jQ0);
    }

    public final void s0(di5.l lVar) {
        r1 r1Var;
        z4 z4Var;
        Reference referencePoll;
        v2 w4Var;
        di5.l lVar2 = this.f332357n;
        w wVar = this.f332354h;
        boolean z16 = (lVar2 == lVar && kotlin.jvm.internal.o.b(this.f332358o, wVar.f332497v) && this.f332359p == wVar.f332499x) ? false : true;
        this.f332357n = lVar;
        this.f332358o = wVar.f332497v;
        this.f332359p = wVar.f332499x;
        boolean zM0 = m0();
        di5.a invalidateParentLayer = this.f332369z;
        Object obj = null;
        if (!zM0 || lVar == null) {
            o1 o1Var = this.B;
            if (o1Var != null) {
                o1Var.destroy();
                wVar.N = true;
                ((y0) invalidateParentLayer).invoke();
                if (m0() && (r1Var = wVar.f332488m) != null) {
                    ((AndroidComposeView) r1Var).m(wVar);
                }
            }
            this.B = null;
            this.A = false;
            return;
        }
        if (this.B != null) {
            if (z16) {
                B0();
                return;
            }
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) q0.a(wVar);
        kotlin.jvm.internal.o.g(invalidateParentLayer, "invalidateParentLayer");
        do {
            z4Var = androidComposeView.f6168z1;
            referencePoll = z4Var.f6529b.poll();
            if (referencePoll != null) {
                z4Var.f6528a.k(referencePoll);
            }
        } while (referencePoll != null);
        while (true) {
            k1.i iVar = z4Var.f6528a;
            if (!iVar.j()) {
                break;
            }
            Object obj2 = ((Reference) iVar.m(iVar.f285542f - 1)).get();
            if (obj2 != null) {
                obj = obj2;
                break;
            }
        }
        o1 v4Var = (o1) obj;
        if (v4Var != null) {
            v4Var.b(this, invalidateParentLayer);
        } else if (androidComposeView.isHardwareAccelerated() && androidComposeView.U) {
            try {
                v4Var = new v3(androidComposeView, this, invalidateParentLayer);
            } catch (Throwable unused) {
                androidComposeView.U = false;
            }
        } else {
            if (androidComposeView.G == null) {
                t4 t4Var = v4.f6452s;
                if (!v4.f6456w) {
                    t4Var.a(new View(androidComposeView.getContext()));
                }
                if (v4.f6457x) {
                    Context context = androidComposeView.getContext();
                    kotlin.jvm.internal.o.f(context, "context");
                    w4Var = new v2(context);
                } else {
                    Context context2 = androidComposeView.getContext();
                    kotlin.jvm.internal.o.f(context2, "context");
                    w4Var = new w4(context2);
                }
                androidComposeView.G = w4Var;
                androidComposeView.addView(w4Var);
            }
            v2 v2Var = androidComposeView.G;
            kotlin.jvm.internal.o.d(v2Var);
            v4Var = new v4(androidComposeView, v2Var, this, invalidateParentLayer);
        }
        v4Var.e(this.f316014f);
        v4Var.g(this.f332364u);
        this.B = v4Var;
        B0();
        wVar.N = true;
        ((y0) invalidateParentLayer).invoke();
    }

    public final void t0() {
        p0[] p0VarArr = this.f332368y;
        if (p.a(p0VarArr, 5)) {
            t1.m mVarG = t1.z.g((t1.m) t1.z.f360213a.a(), null);
            try {
                t1.m mVarI = mVarG.i();
                try {
                    for (p0 p0Var = p0VarArr[5]; p0Var != null; p0Var = p0Var.f332455f) {
                        ((o2.h1) ((a2) p0Var).f332454e).C(this.f316014f);
                    }
                } finally {
                    mVarG.o(mVarI);
                }
            } finally {
                mVarG.c();
            }
        }
    }

    public void u0() {
        o1 o1Var = this.B;
        if (o1Var != null) {
            o1Var.invalidate();
        }
    }

    public abstract void v0(a2.u uVar);

    public final void w0(z1.d bounds, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(bounds, "bounds");
        o1 o1Var = this.B;
        if (o1Var != null) {
            if (this.f332356m) {
                if (z17) {
                    long jD0 = d0();
                    float fD = z1.k.d(jD0) / 2.0f;
                    float fB = z1.k.b(jD0) / 2.0f;
                    long j16 = this.f316014f;
                    bounds.a(-fD, -fB, ((int) (j16 >> 32)) + fD, i3.q.b(j16) + fB);
                } else if (z16) {
                    long j17 = this.f316014f;
                    bounds.a(0.0f, 0.0f, (int) (j17 >> 32), i3.q.b(j17));
                }
                if (bounds.b()) {
                    return;
                }
            }
            o1Var.c(bounds, false);
        }
        long j18 = this.f332364u;
        int i16 = i3.m.f266506c;
        float f16 = (int) (j18 >> 32);
        bounds.f441003a += f16;
        bounds.f441005c += f16;
        float fB2 = i3.m.b(j18);
        bounds.f441004b += fB2;
        bounds.f441006d += fB2;
    }

    public final void x0(o2.t0 value) {
        w wVarN;
        kotlin.jvm.internal.o.g(value, "value");
        o2.t0 t0Var = this.f332362s;
        if (value != t0Var) {
            this.f332362s = value;
            w wVar = this.f332354h;
            if (t0Var == null || value.getWidth() != t0Var.getWidth() || value.getHeight() != t0Var.getHeight()) {
                int width = value.getWidth();
                int height = value.getHeight();
                o1 o1Var = this.B;
                if (o1Var != null) {
                    o1Var.e(i3.r.a(width, height));
                } else {
                    c1 c1Var = this.f332355i;
                    if (c1Var != null) {
                        c1Var.l0();
                    }
                }
                r1 r1Var = wVar.f332488m;
                if (r1Var != null) {
                    ((AndroidComposeView) r1Var).m(wVar);
                }
                C(i3.r.a(width, height));
                for (p0 p0Var = this.f332368y[0]; p0Var != null; p0Var = p0Var.f332455f) {
                    ((o) p0Var).f332449m = true;
                }
            }
            Map map = this.f332363t;
            if ((!(map == null || map.isEmpty()) || (!value.c().isEmpty())) && !kotlin.jvm.internal.o.b(value.c(), this.f332363t)) {
                c1 c1VarG0 = g0();
                if (kotlin.jvm.internal.o.b(c1VarG0 != null ? c1VarG0.f332354h : null, wVar)) {
                    w wVarN2 = wVar.n();
                    if (wVarN2 != null) {
                        wVarN2.C();
                    }
                    n0 n0Var = wVar.f332501z;
                    if (n0Var.f332431c) {
                        w wVarN3 = wVar.n();
                        if (wVarN3 != null) {
                            wVarN3.I(false);
                        }
                    } else if (n0Var.f332432d && (wVarN = wVar.n()) != null) {
                        wVarN.H(false);
                    }
                } else {
                    wVar.C();
                }
                wVar.f332501z.f332430b = true;
                Map linkedHashMap = this.f332363t;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    this.f332363t = linkedHashMap;
                }
                linkedHashMap.clear();
                linkedHashMap.putAll(value.c());
            }
        }
    }

    @Override // o2.m1
    public void y(long j16, float f16, di5.l lVar) {
        s0(lVar);
        long j17 = this.f332364u;
        int i16 = i3.m.f266506c;
        if (!(j17 == j16)) {
            this.f332364u = j16;
            o1 o1Var = this.B;
            if (o1Var != null) {
                o1Var.g(j16);
            } else {
                c1 c1Var = this.f332355i;
                if (c1Var != null) {
                    c1Var.l0();
                }
            }
            c1 c1VarG0 = g0();
            w wVar = c1VarG0 != null ? c1VarG0.f332354h : null;
            w wVar2 = this.f332354h;
            if (kotlin.jvm.internal.o.b(wVar, wVar2)) {
                w wVarN = wVar2.n();
                if (wVarN != null) {
                    wVarN.C();
                }
            } else {
                wVar2.C();
            }
            r1 r1Var = wVar2.f332488m;
            if (r1Var != null) {
                ((AndroidComposeView) r1Var).m(wVar2);
            }
        }
        this.f332365v = f16;
    }

    public final boolean y0() {
        x1 x1Var = (x1) this.f332368y[1];
        if (x1Var != null && x1Var.c()) {
            return true;
        }
        c1 c1VarG0 = g0();
        return c1VarG0 != null && c1VarG0.y0();
    }

    public final void z0(p0 p0Var, v0 v0Var, long j16, s sVar, boolean z16, boolean z17, float f16) {
        if (p0Var == null) {
            k0(v0Var, j16, sVar, z16, z17);
            return;
        }
        if (!v0Var.c(p0Var)) {
            z0(p0Var.f332455f, v0Var, j16, sVar, z16, z17, f16);
            return;
        }
        Object objB = v0Var.b(p0Var);
        a1 a1Var = new a1(this, p0Var, v0Var, j16, sVar, z16, z17, f16);
        sVar.getClass();
        if (sVar.f332466f == ph5.c0.h(sVar)) {
            sVar.e(objB, f16, z17, a1Var);
            if (sVar.f332466f + 1 == ph5.c0.h(sVar)) {
                sVar.g();
                return;
            }
            return;
        }
        long jD = sVar.d();
        int i16 = sVar.f332466f;
        sVar.f332466f = ph5.c0.h(sVar);
        sVar.e(objB, f16, z17, a1Var);
        if (sVar.f332466f + 1 < ph5.c0.h(sVar) && k.a(jD, sVar.d()) > 0) {
            int i17 = sVar.f332466f + 1;
            int i18 = i16 + 1;
            Object[] objArr = sVar.f332464d;
            ph5.v.k(objArr, objArr, i18, i17, sVar.f332467g);
            long[] jArr = sVar.f332465e;
            int i19 = sVar.f332467g;
            kotlin.jvm.internal.o.g(jArr, "<this>");
            System.arraycopy(jArr, i17, jArr, i18, i19 - i17);
            sVar.f332466f = ((sVar.f332467g + i16) - sVar.f332466f) - 1;
        }
        sVar.g();
        sVar.f332466f = i16;
    }
}
