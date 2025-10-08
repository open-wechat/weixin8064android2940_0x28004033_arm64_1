package j7;

import java.util.List;

/* loaded from: classes14.dex */
public class r1 implements Cloneable {
    public n1 A;
    public Boolean B;
    public g0 C;
    public String D;
    public String E;
    public String F;
    public Boolean G;
    public Boolean H;
    public b2 I;

    /* renamed from: J */
    public Float f277931J;
    public String K;
    public i1 L;
    public String M;
    public b2 N;
    public Float P;
    public b2 Q;
    public Float R;
    public q1 S;
    public m1 T;

    /* renamed from: d */
    public long f277932d = 0;

    /* renamed from: e */
    public b2 f277933e;

    /* renamed from: f */
    public i1 f277934f;

    /* renamed from: g */
    public Float f277935g;

    /* renamed from: h */
    public b2 f277936h;

    /* renamed from: i */
    public Float f277937i;

    /* renamed from: m */
    public t0 f277938m;

    /* renamed from: n */
    public k1 f277939n;

    /* renamed from: o */
    public l1 f277940o;

    /* renamed from: p */
    public Float f277941p;

    /* renamed from: q */
    public t0[] f277942q;

    /* renamed from: r */
    public t0 f277943r;

    /* renamed from: s */
    public Float f277944s;

    /* renamed from: t */
    public j0 f277945t;

    /* renamed from: u */
    public List f277946u;

    /* renamed from: v */
    public t0 f277947v;

    /* renamed from: w */
    public Integer f277948w;

    /* renamed from: x */
    public j1 f277949x;

    /* renamed from: y */
    public o1 f277950y;

    /* renamed from: z */
    public p1 f277951z;

    public static r1 a() {
        r1 r1Var = new r1();
        r1Var.f277932d = -1L;
        j0 j0Var = j0.f277832e;
        r1Var.f277933e = j0Var;
        i1 i1Var = i1.NonZero;
        r1Var.f277934f = i1Var;
        Float fValueOf = Float.valueOf(1.0f);
        r1Var.f277935g = fValueOf;
        r1Var.f277936h = null;
        r1Var.f277937i = fValueOf;
        r1Var.f277938m = new t0(1.0f);
        r1Var.f277939n = k1.Butt;
        r1Var.f277940o = l1.Miter;
        r1Var.f277941p = Float.valueOf(4.0f);
        r1Var.f277942q = null;
        r1Var.f277943r = new t0(0.0f);
        r1Var.f277944s = fValueOf;
        r1Var.f277945t = j0Var;
        r1Var.f277946u = null;
        r1Var.f277947v = new t0(12.0f, q2.pt);
        r1Var.f277948w = 400;
        r1Var.f277949x = j1.Normal;
        r1Var.f277950y = o1.None;
        r1Var.f277951z = p1.LTR;
        r1Var.A = n1.Start;
        Boolean bool = Boolean.TRUE;
        r1Var.B = bool;
        r1Var.C = null;
        r1Var.D = null;
        r1Var.E = null;
        r1Var.F = null;
        r1Var.G = bool;
        r1Var.H = bool;
        r1Var.I = j0Var;
        r1Var.f277931J = fValueOf;
        r1Var.K = null;
        r1Var.L = i1Var;
        r1Var.M = null;
        r1Var.N = null;
        r1Var.P = fValueOf;
        r1Var.Q = null;
        r1Var.R = fValueOf;
        r1Var.S = q1.None;
        r1Var.T = m1.auto;
        return r1Var;
    }

    public Object clone() {
        r1 r1Var = (r1) super.clone();
        t0[] t0VarArr = this.f277942q;
        if (t0VarArr != null) {
            r1Var.f277942q = (t0[]) t0VarArr.clone();
        }
        return r1Var;
    }
}
