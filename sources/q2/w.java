package q2;

import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.k3;
import androidx.compose.ui.platform.q4;
import j1.u2;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public final class w implements o2.q0, o2.p1, s1, g, q1 {
    public boolean A;
    public int B;
    public int C;
    public int D;
    public e0 E;
    public e0 F;
    public e0 G;
    public boolean H;
    public final c1 I;

    /* renamed from: J */
    public final n1 f332481J;
    public float K;
    public o2.p0 L;
    public c1 M;
    public boolean N;
    public final j1 P;
    public j1 Q;
    public v1.t R;
    public di5.l S;
    public di5.l T;
    public k1.i U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public final Comparator Z;

    /* renamed from: d */
    public final boolean f332482d;

    /* renamed from: e */
    public int f332483e;

    /* renamed from: f */
    public final k1.i f332484f;

    /* renamed from: g */
    public k1.i f332485g;

    /* renamed from: h */
    public boolean f332486h;

    /* renamed from: i */
    public w f332487i;

    /* renamed from: m */
    public r1 f332488m;

    /* renamed from: n */
    public int f332489n;

    /* renamed from: o */
    public c0 f332490o;

    /* renamed from: p */
    public final k1.i f332491p;

    /* renamed from: q */
    public boolean f332492q;

    /* renamed from: r */
    public final k1.i f332493r;

    /* renamed from: s */
    public boolean f332494s;

    /* renamed from: t */
    public o2.s0 f332495t;

    /* renamed from: u */
    public final v f332496u;

    /* renamed from: v */
    public i3.f f332497v;

    /* renamed from: w */
    public final o2.w0 f332498w;

    /* renamed from: x */
    public i3.s f332499x;

    /* renamed from: y */
    public q4 f332500y;

    /* renamed from: z */
    public final n0 f332501z;

    /* renamed from: p0 */
    public static final d0 f332477p0 = new z();

    /* renamed from: x0 */
    public static final di5.a f332479x0 = x.f332513d;

    /* renamed from: y0 */
    public static final q4 f332480y0 = new y();

    /* renamed from: l1 */
    public static final p2.f f332476l1 = p2.c.a(a0.f332338d);

    /* renamed from: p1 */
    public static final b0 f332478p1 = new b0();

    public w(boolean z16) {
        this.f332482d = z16;
        this.f332484f = new k1.i(new w[16], 0);
        this.f332490o = c0.Idle;
        this.f332491p = new k1.i(new e1[16], 0);
        this.f332493r = new k1.i(new w[16], 0);
        this.f332494s = true;
        this.f332495t = f332477p0;
        this.f332496u = new v(this);
        this.f332497v = new i3.g(1.0f, 1.0f);
        this.f332498w = new j0(this);
        this.f332499x = i3.s.Ltr;
        this.f332500y = f332480y0;
        this.f332501z = new n0(this);
        this.B = Integer.MAX_VALUE;
        this.C = Integer.MAX_VALUE;
        e0 e0Var = e0.NotUsed;
        this.E = e0Var;
        this.F = e0Var;
        this.G = e0Var;
        u uVar = new u(this);
        this.I = uVar;
        this.f332481J = new n1(this, uVar);
        this.N = true;
        j1 j1Var = new j1(this, f332478p1);
        this.P = j1Var;
        this.Q = j1Var;
        this.R = v1.p.f377778d;
        this.Z = new w$$a();
    }

    public final void A() {
        if (this.A) {
            int i16 = 0;
            this.A = false;
            k1.i iVarR = r();
            int i17 = iVarR.f285542f;
            if (i17 > 0) {
                Object[] objArr = iVarR.f285540d;
                do {
                    ((w) objArr[i16]).A();
                    i16++;
                } while (i16 < i17);
            }
        }
    }

    public final void B(int i16, int i17, int i18) {
        if (i16 == i17) {
            return;
        }
        for (int i19 = 0; i19 < i18; i19++) {
            int i26 = i16 > i17 ? i16 + i19 : i16;
            int i27 = i16 > i17 ? i17 + i19 : (i17 + i18) - 2;
            k1.i iVar = this.f332484f;
            iVar.a(i27, (w) iVar.m(i26));
        }
        D();
        w();
        I(false);
    }

    public final void C() {
        n0 n0Var = this.f332501z;
        if (n0Var.f332430b) {
            return;
        }
        n0Var.f332430b = true;
        w wVarN = n();
        if (wVarN == null) {
            return;
        }
        if (n0Var.f332431c) {
            wVarN.I(false);
        } else if (n0Var.f332433e) {
            wVarN.H(false);
        }
        if (n0Var.f332434f) {
            I(false);
        }
        if (n0Var.f332435g) {
            wVarN.H(false);
        }
        wVarN.C();
    }

    public final void D() {
        if (!this.f332482d) {
            this.f332494s = true;
            return;
        }
        w wVarN = n();
        if (wVarN != null) {
            wVarN.D();
        }
    }

    public final void E() {
        boolean z16 = this.f332488m != null;
        k1.i iVar = this.f332484f;
        for (int i16 = iVar.f285542f - 1; -1 < i16; i16--) {
            w wVar = (w) iVar.f285540d[i16];
            if (z16) {
                wVar.e();
            }
            wVar.f332487i = null;
        }
        iVar.e();
        D();
        this.f332483e = 0;
        w();
    }

    public final void F(int i16, int i17) {
        if (!(i17 >= 0)) {
            throw new IllegalArgumentException(("count (" + i17 + ") must be greater than 0").toString());
        }
        boolean z16 = this.f332488m != null;
        int i18 = (i17 + i16) - 1;
        if (i16 > i18) {
            return;
        }
        while (true) {
            w wVar = (w) this.f332484f.m(i18);
            D();
            if (z16) {
                wVar.e();
            }
            wVar.f332487i = null;
            if (wVar.f332482d) {
                this.f332483e--;
            }
            w();
            if (i18 == i16) {
                return;
            } else {
                i18--;
            }
        }
    }

    public final void G() {
        if (this.F == e0.NotUsed) {
            c();
        }
        try {
            this.W = true;
            n1 n1Var = this.f332481J;
            if (!n1Var.f332441n) {
                throw new IllegalStateException("Check failed.".toString());
            }
            n1Var.y(n1Var.f332443p, n1Var.f332445r, n1Var.f332444q);
        } finally {
            this.W = false;
        }
    }

    public final void H(boolean z16) {
        r1 r1Var;
        if (this.f332482d || (r1Var = this.f332488m) == null) {
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) r1Var;
        if (androidComposeView.f6133J.h(this, z16)) {
            androidComposeView.s(null);
        }
    }

    public final void I(boolean z16) {
        r1 r1Var;
        w wVarN;
        if (this.f332492q || this.f332482d || (r1Var = this.f332488m) == null) {
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) r1Var;
        if (androidComposeView.f6133J.i(this, z16)) {
            androidComposeView.s(this);
        }
        w wVar = this.f332481J.f332438h;
        w wVarN2 = wVar.n();
        e0 e0Var = wVar.F;
        if (wVarN2 == null || e0Var == e0.NotUsed) {
            return;
        }
        while (wVarN2.F == e0Var && (wVarN = wVarN2.n()) != null) {
            wVarN2 = wVarN;
        }
        int iOrdinal = e0Var.ordinal();
        if (iOrdinal == 0) {
            wVarN2.I(z16);
        } else {
            if (iOrdinal != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
            }
            wVarN2.H(z16);
        }
    }

    public final void J() {
        k1.i iVarR = r();
        int i16 = iVarR.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVarR.f285540d;
            int i17 = 0;
            do {
                w wVar = (w) objArr[i17];
                e0 e0Var = wVar.G;
                wVar.F = e0Var;
                if (e0Var != e0.NotUsed) {
                    wVar.J();
                }
                i17++;
            } while (i17 < i16);
        }
    }

    public void K(i3.f value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (kotlin.jvm.internal.o.b(this.f332497v, value)) {
            return;
        }
        this.f332497v = value;
        I(false);
        w wVarN = n();
        if (wVarN != null) {
            wVarN.u();
        }
        v();
    }

    public void L(o2.s0 value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (kotlin.jvm.internal.o.b(this.f332495t, value)) {
            return;
        }
        this.f332495t = value;
        v vVar = this.f332496u;
        vVar.getClass();
        u2 u2Var = vVar.f332473b;
        if (u2Var != null) {
            u2Var.setValue(value);
        } else {
            vVar.f332474c = value;
        }
        I(false);
    }

    public void M(v1.t value) {
        k1.i iVar;
        w wVarN;
        w wVarN2;
        r1 r1Var;
        j1 j1Var;
        kotlin.jvm.internal.o.g(value, "value");
        if (kotlin.jvm.internal.o.b(value, this.R)) {
            return;
        }
        if (!kotlin.jvm.internal.o.b(this.R, v1.p.f377778d) && !(!this.f332482d)) {
            throw new IllegalArgumentException("Modifiers are not supported on virtual LayoutNodes".toString());
        }
        this.R = value;
        boolean zN = N();
        n1 n1Var = this.f332481J;
        c1 c1Var = n1Var.f332439i;
        c1 c1Var2 = this.I;
        while (true) {
            boolean zB = kotlin.jvm.internal.o.b(c1Var, c1Var2);
            iVar = this.f332491p;
            if (zB) {
                break;
            }
            e1 e1Var = (e1) c1Var;
            iVar.b(e1Var);
            c1Var = e1Var.F;
        }
        c1 c1VarG0 = n1Var.f332439i;
        c1Var2.getClass();
        while (true) {
            if (kotlin.jvm.internal.o.b(c1VarG0, null) || c1VarG0 == null) {
                break;
            }
            p0[] p0VarArr = c1VarG0.f332368y;
            for (p0 p0Var : p0VarArr) {
                for (; p0Var != null; p0Var = p0Var.f332455f) {
                    if (p0Var.f332456g) {
                        p0Var.b();
                    }
                }
            }
            int length = p0VarArr.length;
            for (int i16 = 0; i16 < length; i16++) {
                p0VarArr[i16] = null;
            }
            c1VarG0 = c1VarG0.g0();
        }
        int i17 = iVar.f285542f;
        if (i17 > 0) {
            Object[] objArr = iVar.f285540d;
            int i18 = 0;
            do {
                ((e1) objArr[i18]).H = false;
                i18++;
            } while (i18 < i17);
        }
        value.x(oh5.f0.f319900a, new i0(this));
        c1 c1Var3 = n1Var.f332439i;
        if (u2.y.d(this) != null && x()) {
            r1 r1Var2 = this.f332488m;
            kotlin.jvm.internal.o.d(r1Var2);
            ((AndroidComposeView) r1Var2).n();
        }
        boolean zBooleanValue = ((Boolean) this.R.w(Boolean.FALSE, new g0(this.U))).booleanValue();
        k1.i iVar2 = this.U;
        if (iVar2 != null) {
            iVar2.e();
        }
        o1 o1Var = c1Var2.B;
        if (o1Var != null) {
            o1Var.invalidate();
        }
        c1 c1Var4 = (c1) this.R.w(c1Var2, new k0(this));
        k1.i iVar3 = new k1.i(new i1[16], 0);
        j1 j1Var2 = this.P;
        for (j1 j1Var3 = j1Var2; j1Var3 != null; j1Var3 = j1Var3.f332409f) {
            int i19 = iVar3.f285542f;
            k1.i iVar4 = j1Var3.f332412i;
            iVar3.d(i19, iVar4);
            iVar4.e();
        }
        j1 j1Var4 = (j1) value.x(j1Var2, new m0(this, iVar3));
        this.Q = j1Var4;
        j1 j1Var5 = j1Var4.f332409f;
        j1Var4.f332409f = null;
        if (x()) {
            int i26 = iVar3.f285542f;
            if (i26 > 0) {
                Object[] objArr2 = iVar3.f285540d;
                int i27 = 0;
                while (true) {
                    i1 i1Var = (i1) objArr2[i27];
                    j1Var = j1Var5;
                    i1Var.f332402e.N(i1.f332400h);
                    i1Var.f332404g = false;
                    i27++;
                    if (i27 >= i26) {
                        break;
                    } else {
                        j1Var5 = j1Var;
                    }
                }
            } else {
                j1Var = j1Var5;
            }
            for (j1 j1Var6 = j1Var; j1Var6 != null; j1Var6 = j1Var6.f332409f) {
                j1Var6.a();
            }
            while (j1Var2 != null) {
                j1Var2.f332411h = true;
                r1 r1Var3 = j1Var2.f332407d.f332488m;
                if (r1Var3 != null) {
                    ((AndroidComposeView) r1Var3).r(j1Var2);
                }
                k1.i iVar5 = j1Var2.f332412i;
                int i28 = iVar5.f285542f;
                if (i28 > 0) {
                    Object[] objArr3 = iVar5.f285540d;
                    int i29 = 0;
                    do {
                        i1 i1Var2 = (i1) objArr3[i29];
                        i1Var2.f332404g = true;
                        r1 r1Var4 = i1Var2.f332401d.f332407d.f332488m;
                        if (r1Var4 != null) {
                            ((AndroidComposeView) r1Var4).r(i1Var2);
                        }
                        i29++;
                    } while (i29 < i28);
                }
                j1Var2 = j1Var2.f332409f;
            }
        }
        w wVarN3 = n();
        c1Var4.f332355i = wVarN3 != null ? wVarN3.I : null;
        n1Var.f332439i = c1Var4;
        if (x()) {
            int i36 = iVar.f285542f;
            if (i36 > 0) {
                Object[] objArr4 = iVar.f285540d;
                int i37 = 0;
                do {
                    ((e1) objArr4[i37]).V();
                    i37++;
                } while (i37 < i36);
            }
            for (c1 c1VarG02 = n1Var.f332439i; !kotlin.jvm.internal.o.b(c1VarG02, null) && c1VarG02 != null; c1VarG02 = c1VarG02.g0()) {
                boolean zM0 = c1VarG02.m0();
                p0[] p0VarArr2 = c1VarG02.f332368y;
                if (zM0) {
                    for (p0 p0Var2 : p0VarArr2) {
                        for (; p0Var2 != null; p0Var2 = p0Var2.f332455f) {
                            p0Var2.a();
                        }
                    }
                } else {
                    c1VarG02.f332361r = true;
                    c1VarG02.s0(c1VarG02.f332357n);
                    for (p0 p0Var3 : p0VarArr2) {
                        for (; p0Var3 != null; p0Var3 = p0Var3.f332455f) {
                            p0Var3.a();
                        }
                    }
                }
            }
        }
        iVar.e();
        for (c1 c1VarG03 = n1Var.f332439i; !kotlin.jvm.internal.o.b(c1VarG03, null) && c1VarG03 != null; c1VarG03 = c1VarG03.g0()) {
            c1VarG03.u0();
        }
        if (!kotlin.jvm.internal.o.b(c1Var3, c1Var2) || !kotlin.jvm.internal.o.b(c1Var4, c1Var2)) {
            I(false);
        } else if (this.f332490o == c0.Idle && !this.X && zBooleanValue) {
            I(false);
        } else if (p.a(c1Var2.f332368y, 4) && (r1Var = this.f332488m) != null) {
            AndroidComposeView androidComposeView = (AndroidComposeView) r1Var;
            d1 d1Var = androidComposeView.f6133J;
            d1Var.getClass();
            d1Var.f332376e.b(this);
            androidComposeView.s(null);
        }
        Object obj = n1Var.f332446s;
        Object objG = n1Var.f332439i.g();
        n1Var.f332446s = objG;
        if (!kotlin.jvm.internal.o.b(obj, objG) && (wVarN2 = n()) != null) {
            wVarN2.I(false);
        }
        if ((zN || N()) && (wVarN = n()) != null) {
            wVarN.u();
        }
    }

    public final boolean N() {
        this.I.getClass();
        for (c1 c1VarG0 = this.f332481J.f332439i; !kotlin.jvm.internal.o.b(c1VarG0, null) && c1VarG0 != null; c1VarG0 = c1VarG0.g0()) {
            if (c1VarG0.B != null) {
                return false;
            }
            if (p.a(c1VarG0.f332368y, 0)) {
                return true;
            }
        }
        return true;
    }

    public final void a(r1 owner) {
        kotlin.jvm.internal.o.g(owner, "owner");
        if (!(this.f332488m == null)) {
            throw new IllegalStateException(("Cannot attach " + this + " as it already is attached.  Tree: " + d(0)).toString());
        }
        w wVar = this.f332487i;
        if (!(wVar == null || kotlin.jvm.internal.o.b(wVar.f332488m, owner))) {
            StringBuilder sb6 = new StringBuilder("Attaching to a different owner(");
            sb6.append(owner);
            sb6.append(") than the parent's owner(");
            w wVarN = n();
            sb6.append(wVarN != null ? wVarN.f332488m : null);
            sb6.append("). This tree: ");
            sb6.append(d(0));
            sb6.append(" Parent tree: ");
            w wVar2 = this.f332487i;
            sb6.append(wVar2 != null ? wVar2.d(0) : null);
            throw new IllegalStateException(sb6.toString().toString());
        }
        w wVarN2 = n();
        if (wVarN2 == null) {
            this.A = true;
        }
        this.f332488m = owner;
        this.f332489n = (wVarN2 != null ? wVarN2.f332489n : -1) + 1;
        if (u2.y.d(this) != null) {
            ((AndroidComposeView) owner).n();
        }
        k1.i iVar = this.f332484f;
        int i16 = iVar.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVar.f285540d;
            int i17 = 0;
            do {
                ((w) objArr[i17]).a(owner);
                i17++;
            } while (i17 < i16);
        }
        I(false);
        if (wVarN2 != null) {
            wVarN2.I(false);
        }
        this.I.getClass();
        for (c1 c1VarG0 = this.f332481J.f332439i; !kotlin.jvm.internal.o.b(c1VarG0, null) && c1VarG0 != null; c1VarG0 = c1VarG0.g0()) {
            c1VarG0.f332361r = true;
            c1VarG0.s0(c1VarG0.f332357n);
            for (p0 p0Var : c1VarG0.f332368y) {
                for (; p0Var != null; p0Var = p0Var.f332455f) {
                    p0Var.a();
                }
            }
        }
        for (j1 j1Var = this.P; j1Var != null; j1Var = j1Var.f332409f) {
            j1Var.f332411h = true;
            j1Var.e(j1Var.f332408e.getKey(), false);
            k1.i iVar2 = j1Var.f332412i;
            int i18 = iVar2.f285542f;
            if (i18 > 0) {
                Object[] objArr2 = iVar2.f285540d;
                int i19 = 0;
                do {
                    i1 i1Var = (i1) objArr2[i19];
                    i1Var.f332404g = true;
                    i1Var.d();
                    i19++;
                } while (i19 < i18);
            }
        }
        di5.l lVar = this.S;
        if (lVar != null) {
            lVar.invoke(owner);
        }
    }

    public final void b() {
        this.G = this.F;
        e0 e0Var = e0.NotUsed;
        this.F = e0Var;
        k1.i iVarR = r();
        int i16 = iVarR.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVarR.f285540d;
            int i17 = 0;
            do {
                w wVar = (w) objArr[i17];
                if (wVar.F != e0Var) {
                    wVar.b();
                }
                i17++;
            } while (i17 < i16);
        }
    }

    public final void c() {
        this.G = this.F;
        this.F = e0.NotUsed;
        k1.i iVarR = r();
        int i16 = iVarR.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVarR.f285540d;
            int i17 = 0;
            do {
                w wVar = (w) objArr[i17];
                if (wVar.F == e0.InLayoutBlock) {
                    wVar.c();
                }
                i17++;
            } while (i17 < i16);
        }
    }

    public final String d(int i16) {
        StringBuilder sb6 = new StringBuilder();
        for (int i17 = 0; i17 < i16; i17++) {
            sb6.append("  ");
        }
        sb6.append("|-");
        sb6.append(toString());
        sb6.append('\n');
        k1.i iVarR = r();
        int i18 = iVarR.f285542f;
        if (i18 > 0) {
            Object[] objArr = iVarR.f285540d;
            int i19 = 0;
            do {
                sb6.append(((w) objArr[i19]).d(i16 + 1));
                i19++;
            } while (i19 < i18);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "tree.toString()");
        if (i16 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        kotlin.jvm.internal.o.f(strSubstring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final void e() {
        r1 r1Var = this.f332488m;
        if (r1Var == null) {
            StringBuilder sb6 = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            w wVarN = n();
            sb6.append(wVarN != null ? wVarN.d(0) : null);
            throw new IllegalStateException(sb6.toString().toString());
        }
        w wVarN2 = n();
        if (wVarN2 != null) {
            wVarN2.u();
            wVarN2.I(false);
        }
        n0 n0Var = this.f332501z;
        n0Var.f332430b = true;
        n0Var.f332431c = false;
        n0Var.f332433e = false;
        n0Var.f332432d = false;
        n0Var.f332434f = false;
        n0Var.f332435g = false;
        n0Var.f332436h = null;
        di5.l lVar = this.T;
        if (lVar != null) {
            lVar.invoke(r1Var);
        }
        for (j1 j1Var = this.P; j1Var != null; j1Var = j1Var.f332409f) {
            j1Var.a();
        }
        this.I.getClass();
        for (c1 c1VarG0 = this.f332481J.f332439i; !kotlin.jvm.internal.o.b(c1VarG0, null) && c1VarG0 != null; c1VarG0 = c1VarG0.g0()) {
            c1VarG0.V();
        }
        if (u2.y.d(this) != null) {
            ((AndroidComposeView) r1Var).n();
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) r1Var;
        d1 d1Var = androidComposeView.f6133J;
        d1Var.getClass();
        d1Var.f332373b.b(this);
        androidComposeView.A = true;
        this.f332488m = null;
        this.f332489n = 0;
        k1.i iVar = this.f332484f;
        int i16 = iVar.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVar.f285540d;
            int i17 = 0;
            do {
                ((w) objArr[i17]).e();
                i17++;
            } while (i17 < i16);
        }
        this.B = Integer.MAX_VALUE;
        this.C = Integer.MAX_VALUE;
        this.A = false;
    }

    public final void f(a2.u canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        this.f332481J.f332439i.X(canvas);
    }

    @Override // o2.t
    public Object g() {
        return this.f332481J.f332446s;
    }

    @Override // o2.t
    public int h(int i16) {
        return this.f332481J.h(i16);
    }

    public void i() {
        I(false);
        n1 n1Var = this.f332481J;
        i3.c cVar = n1Var.f332440m ? new i3.c(n1Var.f316015g) : null;
        if (cVar == null) {
            r1 r1Var = this.f332488m;
            if (r1Var != null) {
                p1.a(r1Var, false, 1, null);
                return;
            }
            return;
        }
        r1 r1Var2 = this.f332488m;
        if (r1Var2 != null) {
            d1 d1Var = ((AndroidComposeView) r1Var2).f6133J;
            d1Var.f(this, cVar.f266494a);
            d1Var.b(false);
        }
    }

    @Override // q2.s1
    public boolean isValid() {
        return x();
    }

    @Override // o2.t
    public int j(int i16) {
        return this.f332481J.j(i16);
    }

    public final List k() {
        k1.i iVarR = r();
        List list = iVarR.f285541e;
        if (list != null) {
            return list;
        }
        k1.f fVar = new k1.f(iVarR);
        iVarR.f285541e = fVar;
        return fVar;
    }

    public final List l() {
        k1.i iVar = this.f332484f;
        List list = iVar.f285541e;
        if (list != null) {
            return list;
        }
        k1.f fVar = new k1.f(iVar);
        iVar.f285541e = fVar;
        return fVar;
    }

    @Override // o2.t
    public int m(int i16) {
        return this.f332481J.m(i16);
    }

    public final w n() {
        w wVar = this.f332487i;
        boolean z16 = false;
        if (wVar != null && wVar.f332482d) {
            z16 = true;
        }
        if (!z16) {
            return wVar;
        }
        if (wVar != null) {
            return wVar.n();
        }
        return null;
    }

    @Override // o2.t
    public int o(int i16) {
        return this.f332481J.o(i16);
    }

    @Override // o2.q0
    public o2.m1 p(long j16) {
        if (this.F == e0.NotUsed) {
            b();
        }
        n1 n1Var = this.f332481J;
        n1Var.p(j16);
        return n1Var;
    }

    public final k1.i q() {
        boolean z16 = this.f332494s;
        k1.i iVar = this.f332493r;
        if (z16) {
            iVar.e();
            iVar.d(iVar.f285542f, r());
            Comparator comparator = this.Z;
            kotlin.jvm.internal.o.g(comparator, "comparator");
            Object[] objArr = iVar.f285540d;
            int i16 = iVar.f285542f;
            kotlin.jvm.internal.o.g(objArr, "<this>");
            Arrays.sort(objArr, 0, i16, comparator);
            this.f332494s = false;
        }
        return iVar;
    }

    public final k1.i r() {
        int i16 = this.f332483e;
        k1.i iVar = this.f332484f;
        if (i16 == 0) {
            return iVar;
        }
        if (this.f332486h) {
            int i17 = 0;
            this.f332486h = false;
            k1.i iVar2 = this.f332485g;
            if (iVar2 == null) {
                iVar2 = new k1.i(new w[16], 0);
                this.f332485g = iVar2;
            }
            iVar2.e();
            int i18 = iVar.f285542f;
            if (i18 > 0) {
                Object[] objArr = iVar.f285540d;
                do {
                    w wVar = (w) objArr[i17];
                    if (wVar.f332482d) {
                        iVar2.d(iVar2.f285542f, wVar.r());
                    } else {
                        iVar2.b(wVar);
                    }
                    i17++;
                } while (i17 < i18);
            }
        }
        k1.i iVar3 = this.f332485g;
        kotlin.jvm.internal.o.d(iVar3);
        return iVar3;
    }

    public final void s(long j16, s hitTestResult, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(hitTestResult, "hitTestResult");
        n1 n1Var = this.f332481J;
        long jA0 = n1Var.f332439i.a0(j16);
        c1 c1Var = n1Var.f332439i;
        a2.x0 x0Var = c1.C;
        c1Var.j0(c1.D, jA0, hitTestResult, z16, z17);
    }

    public final void t(int i16, w instance) {
        kotlin.jvm.internal.o.g(instance, "instance");
        if (!(instance.f332487i == null)) {
            StringBuilder sb6 = new StringBuilder("Cannot insert ");
            sb6.append(instance);
            sb6.append(" because it already has a parent. This tree: ");
            sb6.append(d(0));
            sb6.append(" Other tree: ");
            w wVar = instance.f332487i;
            sb6.append(wVar != null ? wVar.d(0) : null);
            throw new IllegalStateException(sb6.toString().toString());
        }
        if (!(instance.f332488m == null)) {
            throw new IllegalStateException(("Cannot insert " + instance + " because it already has an owner. This tree: " + d(0) + " Other tree: " + instance.d(0)).toString());
        }
        instance.f332487i = this;
        this.f332484f.a(i16, instance);
        D();
        if (instance.f332482d) {
            if (!(!this.f332482d)) {
                throw new IllegalArgumentException("Virtual LayoutNode can't be added into a virtual parent".toString());
            }
            this.f332483e++;
        }
        w();
        instance.f332481J.f332439i.f332355i = this.I;
        r1 r1Var = this.f332488m;
        if (r1Var != null) {
            instance.a(r1Var);
        }
    }

    public String toString() {
        return k3.a(this, null) + " children: " + k().size() + " measurePolicy: " + this.f332495t;
    }

    public final void u() {
        if (this.N) {
            c1 c1Var = this.I;
            c1 c1Var2 = this.f332481J.f332439i.f332355i;
            this.M = null;
            while (true) {
                if (kotlin.jvm.internal.o.b(c1Var, c1Var2)) {
                    break;
                }
                if ((c1Var != null ? c1Var.B : null) != null) {
                    this.M = c1Var;
                    break;
                }
                c1Var = c1Var != null ? c1Var.f332355i : null;
            }
        }
        c1 c1Var3 = this.M;
        if (c1Var3 != null && c1Var3.B == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (c1Var3 != null) {
            c1Var3.l0();
            return;
        }
        w wVarN = n();
        if (wVarN != null) {
            wVarN.u();
        }
    }

    public final void v() {
        c1 c1Var = this.f332481J.f332439i;
        c1 c1Var2 = this.I;
        while (!kotlin.jvm.internal.o.b(c1Var, c1Var2)) {
            e1 e1Var = (e1) c1Var;
            o1 o1Var = e1Var.B;
            if (o1Var != null) {
                o1Var.invalidate();
            }
            c1Var = e1Var.F;
        }
        o1 o1Var2 = c1Var2.B;
        if (o1Var2 != null) {
            o1Var2.invalidate();
        }
    }

    public final void w() {
        w wVarN;
        if (this.f332483e > 0) {
            this.f332486h = true;
        }
        if (!this.f332482d || (wVarN = n()) == null) {
            return;
        }
        wVarN.f332486h = true;
    }

    public boolean x() {
        return this.f332488m != null;
    }

    public final void y() {
        c1 c1Var;
        k1.i iVarR;
        int i16;
        boolean zO;
        n0 n0Var = this.f332501z;
        n0Var.c();
        if (this.Y && (i16 = (iVarR = r()).f285542f) > 0) {
            Object[] objArr = iVarR.f285540d;
            int i17 = 0;
            do {
                w wVar = (w) objArr[i17];
                if (wVar.X && wVar.E == e0.InMeasureBlock) {
                    n1 n1Var = wVar.f332481J;
                    i3.c cVar = n1Var.f332440m ? new i3.c(n1Var.f316015g) : null;
                    if (cVar != null) {
                        if (wVar.F == e0.NotUsed) {
                            wVar.b();
                        }
                        zO = n1Var.O(cVar.f266494a);
                    } else {
                        zO = false;
                    }
                    if (zO) {
                        I(false);
                    }
                }
                i17++;
            } while (i17 < i16);
        }
        if (this.Y) {
            this.Y = false;
            this.f332490o = c0.LayingOut;
            w1 snapshotObserver = q0.a(this).getSnapshotObserver();
            h0 h0Var = new h0(this);
            snapshotObserver.getClass();
            snapshotObserver.a(this, snapshotObserver.f332511c, h0Var);
            this.f332490o = c0.Idle;
        }
        if (n0Var.f332432d) {
            n0Var.f332433e = true;
        }
        if (n0Var.f332430b) {
            n0Var.c();
            if (n0Var.f332436h != null) {
                HashMap map = (HashMap) n0Var.f332437i;
                map.clear();
                w wVar2 = n0Var.f332429a;
                k1.i iVarR2 = wVar2.r();
                int i18 = iVarR2.f285542f;
                c1 c1Var2 = wVar2.I;
                if (i18 > 0) {
                    Object[] objArr2 = iVarR2.f285540d;
                    int i19 = 0;
                    do {
                        w wVar3 = (w) objArr2[i19];
                        if (wVar3.A) {
                            n0 n0Var2 = wVar3.f332501z;
                            if (n0Var2.f332430b) {
                                wVar3.y();
                            }
                            Iterator it = ((HashMap) n0Var2.f332437i).entrySet().iterator();
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                c1Var = wVar3.I;
                                if (!zHasNext) {
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                n0.b(n0Var, (o2.a) entry.getKey(), ((Number) entry.getValue()).intValue(), c1Var);
                            }
                            c1 c1Var3 = c1Var.f332355i;
                            kotlin.jvm.internal.o.d(c1Var3);
                            while (!kotlin.jvm.internal.o.b(c1Var3, c1Var2)) {
                                for (o2.a aVar : c1Var3.b0().c().keySet()) {
                                    n0.b(n0Var, aVar, c1Var3.e(aVar), c1Var3);
                                }
                                c1Var3 = c1Var3.f332355i;
                                kotlin.jvm.internal.o.d(c1Var3);
                            }
                        }
                        i19++;
                    } while (i19 < i18);
                }
                map.putAll(c1Var2.b0().c());
                n0Var.f332430b = false;
            }
        }
    }

    public final void z() {
        this.A = true;
        this.I.getClass();
        for (c1 c1VarG0 = this.f332481J.f332439i; !kotlin.jvm.internal.o.b(c1VarG0, null) && c1VarG0 != null; c1VarG0 = c1VarG0.g0()) {
            if (c1VarG0.A) {
                c1VarG0.l0();
            }
        }
        k1.i iVarR = r();
        int i16 = iVarR.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVarR.f285540d;
            int i17 = 0;
            do {
                w wVar = (w) objArr[i17];
                if (wVar.B != Integer.MAX_VALUE) {
                    wVar.z();
                    if (f0.f332393a[wVar.f332490o.ordinal()] != 1) {
                        throw new IllegalStateException("Unexpected state " + wVar.f332490o);
                    }
                    if (wVar.X) {
                        wVar.I(true);
                    } else if (wVar.Y) {
                        wVar.H(true);
                    }
                }
                i17++;
            } while (i17 < i16);
        }
    }

    public /* synthetic */ w(boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? false : z16);
    }
}
