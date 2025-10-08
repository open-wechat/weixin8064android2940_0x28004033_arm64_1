package bb5;

import android.view.View;
import cb5.p0;
import db5.e0;
import db5.n;
import eb5.a1;
import eb5.d0;
import eb5.l0;
import eb5.m0;
import eb5.r0;
import eb5.s0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.y0;
import oh5.f0;
import wa5.h;
import wa5.k;
import wa5.q;
import wa5.v;
import wa5.w;

/* loaded from: classes14.dex */
public final class g {
    public final i2 A;
    public final i2 B;
    public final i2 C;
    public final i2 D;
    public final i2 E;
    public final i2 F;
    public final i2 G;
    public final i2 H;
    public final i2 I;

    /* renamed from: J */
    public final i2 f14106J;
    public final i2 K;
    public final i2 L;
    public final i2 M;
    public final i2 N;
    public final i2 O;
    public final i2 P;
    public final e3 Q;
    public final e3 R;
    public final e3 S;
    public final e3 T;
    public final e3 U;
    public final e3 V;
    public final e3 W;

    /* renamed from: a */
    public final k f14107a;

    /* renamed from: b */
    public final View f14108b;

    /* renamed from: c */
    public final a1 f14109c;

    /* renamed from: d */
    public final i2 f14110d;

    /* renamed from: e */
    public final i2 f14111e;

    /* renamed from: f */
    public final i2 f14112f;

    /* renamed from: g */
    public final i2 f14113g;

    /* renamed from: h */
    public final i2 f14114h;

    /* renamed from: i */
    public final i2 f14115i;

    /* renamed from: j */
    public final i2 f14116j;

    /* renamed from: k */
    public final i2 f14117k;

    /* renamed from: l */
    public final i2 f14118l;

    /* renamed from: m */
    public final i2 f14119m;

    /* renamed from: n */
    public final i2 f14120n;

    /* renamed from: o */
    public final e3 f14121o;

    /* renamed from: p */
    public final e3 f14122p;

    /* renamed from: q */
    public final e3 f14123q;

    /* renamed from: r */
    public final e3 f14124r;

    /* renamed from: s */
    public final e3 f14125s;

    /* renamed from: t */
    public final e3 f14126t;

    /* renamed from: u */
    public final e3 f14127u;

    /* renamed from: v */
    public final i2 f14128v;

    /* renamed from: w */
    public final i2 f14129w;

    /* renamed from: x */
    public final i2 f14130x;

    /* renamed from: y */
    public final i2 f14131y;

    /* renamed from: z */
    public final i2 f14132z;

    public g(k logger, View view) {
        o.g(logger, "logger");
        o.g(view, "view");
        this.f14107a = logger;
        this.f14108b = view;
        a1 a1Var = new a1(logger, "ZoomableEngine", new p0(view), new f(this));
        this.f14109c = a1Var;
        i2 i2VarA = h3.a(new wa5.g(a1Var.f220155e));
        this.f14110d = i2VarA;
        i2 i2VarA2 = h3.a(new wa5.g(a1Var.f220156f));
        this.f14111e = i2VarA2;
        i2 i2VarA3 = h3.a(new wa5.g(a1Var.f220157g));
        this.f14112f = i2VarA3;
        i2 i2VarA4 = h3.a(a1Var.f220158h);
        this.f14113g = i2VarA4;
        i2 i2VarA5 = h3.a(a1Var.f220159i);
        this.f14114h = i2VarA5;
        this.f14115i = h3.a(Boolean.valueOf(a1Var.f220160j));
        this.f14116j = h3.a(a1Var.f220161k);
        this.f14117k = h3.a(Boolean.valueOf(a1Var.f220163m));
        this.f14118l = h3.a(Boolean.valueOf(a1Var.f220164n));
        i2 i2VarA6 = h3.a(a1Var.f220165o);
        this.f14119m = h3.a(d.f14100c);
        this.f14120n = h3.a(Boolean.valueOf(a1Var.f220167q));
        i2 i2VarA7 = h3.a(0);
        this.f14121o = i2VarA;
        this.f14122p = i2VarA2;
        this.f14123q = i2VarA3;
        this.f14124r = i2VarA4;
        this.f14125s = i2VarA5;
        this.f14126t = i2VarA6;
        this.f14127u = i2VarA7;
        i2 i2VarA8 = h3.a(a1Var.f220171u);
        this.f14128v = i2VarA8;
        this.f14129w = h3.a(a1Var.f220169s);
        this.f14130x = h3.a(a1Var.f220170t);
        i2 i2VarA9 = h3.a(Float.valueOf(a1Var.f220172v));
        this.f14131y = i2VarA9;
        i2 i2VarA10 = h3.a(Float.valueOf(a1Var.f220173w));
        this.f14132z = i2VarA10;
        i2 i2VarA11 = h3.a(Float.valueOf(a1Var.f220174x));
        this.A = i2VarA11;
        this.B = h3.a(a1Var.f220175y);
        this.C = h3.a(wa5.o.d(a1Var.f220175y));
        this.D = h3.a(a1Var.f220176z);
        this.E = h3.a(wa5.o.d(a1Var.f220176z));
        i2 i2VarA12 = h3.a(a1Var.A);
        this.F = i2VarA12;
        this.G = h3.a(wa5.o.d(a1Var.A));
        i2 i2VarA13 = h3.a(a1Var.B);
        this.H = i2VarA13;
        this.I = h3.a(wa5.o.d(a1Var.B));
        this.f14106J = h3.a(new q(a1Var.C));
        this.K = h3.a(a1Var.D);
        this.L = h3.a(wa5.o.d(a1Var.D));
        this.M = h3.a(a1Var.F);
        this.N = h3.a(wa5.o.d(a1Var.F));
        this.O = h3.a(a1Var.E);
        i2 i2VarA14 = h3.a(Integer.valueOf(a1Var.G));
        this.P = i2VarA14;
        this.Q = i2VarA8;
        this.R = i2VarA9;
        this.S = i2VarA10;
        this.T = i2VarA11;
        this.U = i2VarA12;
        this.V = i2VarA13;
        this.W = i2VarA14;
        view.addOnAttachStateChangeListener(new e(this));
        view.isAttachedToWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0036 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0038 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(boolean r3, int r4) {
        /*
            r2 = this;
            eb5.a1 r0 = r2.f14109c
            db5.i0 r0 = r0.E
            java.lang.String r1 = "scrollEdge"
            kotlin.jvm.internal.o.g(r0, r1)
            if (r3 == 0) goto L21
            db5.v r3 = r0.f209870a
            if (r4 <= 0) goto L18
            db5.v r4 = db5.v.f209889f
            if (r3 == r4) goto L38
            db5.v r4 = db5.v.f209890g
            if (r3 == r4) goto L38
            goto L36
        L18:
            db5.v r4 = db5.v.f209888e
            if (r3 == r4) goto L38
            db5.v r4 = db5.v.f209890g
            if (r3 == r4) goto L38
            goto L36
        L21:
            db5.v r3 = r0.f209871b
            if (r4 <= 0) goto L2e
            db5.v r4 = db5.v.f209889f
            if (r3 == r4) goto L38
            db5.v r4 = db5.v.f209890g
            if (r3 == r4) goto L38
            goto L36
        L2e:
            db5.v r4 = db5.v.f209888e
            if (r3 == r4) goto L38
            db5.v r4 = db5.v.f209890g
            if (r3 == r4) goto L38
        L36:
            r3 = 1
            goto L39
        L38:
            r3 = 0
        L39:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: bb5.g.a(boolean, int):boolean");
    }

    public final boolean b(int i16) {
        int iIntValue = ((Number) ((g3) this.f14127u).getValue()).intValue();
        this.f14109c.getClass();
        return (i16 & iIntValue) == 0;
    }

    public final Object c(long j16, long j17, float f16, float f17, Continuation continuation) {
        a1 a1Var = this.f14109c;
        a1Var.getClass();
        Object objF = y0.f(new d0(a1Var, f16, j16, j17, f17, null), continuation);
        uh5.a aVar = uh5.a.f373049d;
        f0 f0Var = f0.f319900a;
        if (objF != aVar) {
            objF = f0Var;
        }
        return objF == aVar ? objF : f0Var;
    }

    public final void d(db5.b alignment) {
        o.g(alignment, "alignment");
        ((g3) this.f14114h).i(alignment);
        a1 a1Var = this.f14109c;
        a1Var.getClass();
        wa5.b.d();
        if (o.b(a1Var.f220159i, alignment)) {
            return;
        }
        a1Var.f220159i = alignment;
        a1Var.f220151a.a(new l0(a1Var, alignment));
        a1.e(a1Var, "alignmentChanged", false, 2, null);
    }

    public final void e(d animationSpec) {
        o.g(animationSpec, "animationSpec");
        ((g3) this.f14119m).i(animationSpec);
        a1 a1Var = this.f14109c;
        a1Var.getClass();
        wa5.b.d();
        if (o.b(a1Var.f220166p, animationSpec)) {
            return;
        }
        a1Var.f220166p = animationSpec;
        a1Var.f220151a.a(new m0(a1Var, animationSpec));
    }

    public final void f(n contentScale) {
        o.g(contentScale, "contentScale");
        ((g3) this.f14113g).i(contentScale);
        a1 a1Var = this.f14109c;
        a1Var.getClass();
        wa5.b.d();
        if (o.b(a1Var.f220158h, contentScale)) {
            return;
        }
        a1Var.f220158h = contentScale;
        a1Var.f220151a.a(new eb5.p0(a1Var, contentScale));
        a1.e(a1Var, "contentScaleChanged", false, 2, null);
    }

    public final void g(boolean z16) {
        ((g3) this.f14120n).i(Boolean.valueOf(z16));
        a1 a1Var = this.f14109c;
        a1Var.getClass();
        wa5.b.d();
        if (a1Var.f220167q != z16) {
            a1Var.f220167q = z16;
            a1Var.f220151a.a(new r0(a1Var, z16));
            a1.e(a1Var, "limitOffsetWithinBaseVisibleRectChanged", false, 2, null);
        }
    }

    public final void h(e0 e0Var) {
        ((g3) this.f14116j).i(e0Var);
        a1 a1Var = this.f14109c;
        a1Var.getClass();
        wa5.b.d();
        if (o.b(a1Var.f220161k, e0Var)) {
            return;
        }
        a1Var.f220161k = e0Var;
        a1Var.f220151a.a(new s0(a1Var, e0Var));
        a1.e(a1Var, "readModeChanged", false, 2, null);
    }

    public String toString() {
        return "ZoomableEngine(containerSize=" + h.f(((wa5.g) ((g3) this.f14121o).getValue()).f390240a) + ", contentSize=" + h.f(((wa5.g) ((g3) this.f14122p).getValue()).f390240a) + ", contentOriginSize=" + h.f(((wa5.g) ((g3) this.f14123q).getValue()).f390240a) + ", contentScale=" + db5.o.a((n) ((g3) this.f14124r).getValue()) + ", alignment=" + db5.c.a((db5.b) ((g3) this.f14125s).getValue()) + ", minScale=" + ab5.a.a(((Number) ((g3) this.R).getValue()).floatValue(), 4) + ", mediumScale=" + ab5.a.a(((Number) ((g3) this.S).getValue()).floatValue(), 4) + ", maxScale=" + ab5.a.a(((Number) ((g3) this.T).getValue()).floatValue(), 4) + ", transform=" + w.c((v) ((g3) this.Q).getValue()) + ')';
    }
}
