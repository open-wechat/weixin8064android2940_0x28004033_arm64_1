package q2;

import androidx.compose.ui.platform.AndroidComposeView;

/* loaded from: classes12.dex */
public final class n1 extends o2.m1 implements o2.q0 {

    /* renamed from: h, reason: collision with root package name */
    public final w f332438h;

    /* renamed from: i, reason: collision with root package name */
    public c1 f332439i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f332440m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f332441n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f332442o;

    /* renamed from: p, reason: collision with root package name */
    public long f332443p;

    /* renamed from: q, reason: collision with root package name */
    public di5.l f332444q;

    /* renamed from: r, reason: collision with root package name */
    public float f332445r;

    /* renamed from: s, reason: collision with root package name */
    public Object f332446s;

    public n1(w layoutNode, c1 outerWrapper) {
        kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
        kotlin.jvm.internal.o.g(outerWrapper, "outerWrapper");
        this.f332438h = layoutNode;
        this.f332439i = outerWrapper;
        int i16 = i3.m.f266506c;
        this.f332443p = i3.m.f266505b;
    }

    public final void N() {
        w wVar = this.f332438h;
        wVar.I(false);
        w wVarN = wVar.n();
        if (wVarN == null || wVar.F != e0.NotUsed) {
            return;
        }
        int iOrdinal = wVarN.f332490o.ordinal();
        e0 e0Var = iOrdinal != 0 ? iOrdinal != 1 ? wVarN.F : e0.InLayoutBlock : e0.InMeasureBlock;
        kotlin.jvm.internal.o.g(e0Var, "<set-?>");
        wVar.F = e0Var;
    }

    public final boolean O(long j16) {
        w layoutNode = this.f332438h;
        r1 r1VarA = q0.a(layoutNode);
        w wVarN = layoutNode.n();
        boolean z16 = true;
        layoutNode.H = layoutNode.H || (wVarN != null && wVarN.H);
        if (!layoutNode.X && i3.c.b(this.f316015g, j16)) {
            kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
            ((AndroidComposeView) r1VarA).f6133J.d(layoutNode);
            layoutNode.J();
            return false;
        }
        layoutNode.f332501z.f332434f = false;
        k1.i iVarR = layoutNode.r();
        int i16 = iVarR.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVarR.f285540d;
            int i17 = 0;
            do {
                ((w) objArr[i17]).f332501z.f332431c = false;
                i17++;
            } while (i17 < i16);
        }
        this.f332440m = true;
        long j17 = this.f332439i.f316014f;
        L(j16);
        c0 c0Var = c0.Measuring;
        layoutNode.f332490o = c0Var;
        layoutNode.X = false;
        w1 snapshotObserver = q0.a(layoutNode).getSnapshotObserver();
        l0 l0Var = new l0(layoutNode, j16);
        snapshotObserver.getClass();
        snapshotObserver.a(layoutNode, snapshotObserver.f332510b, l0Var);
        if (layoutNode.f332490o == c0Var) {
            layoutNode.Y = true;
            layoutNode.f332490o = c0.Idle;
        }
        if (i3.q.a(this.f332439i.f316014f, j17)) {
            c1 c1Var = this.f332439i;
            if (c1Var.f316012d == this.f316012d && c1Var.f316013e == this.f316013e) {
                z16 = false;
            }
        }
        c1 c1Var2 = this.f332439i;
        C(i3.r.a(c1Var2.f316012d, c1Var2.f316013e));
        return z16;
    }

    @Override // o2.x0
    public int e(o2.a alignmentLine) {
        kotlin.jvm.internal.o.g(alignmentLine, "alignmentLine");
        w wVar = this.f332438h;
        w wVarN = wVar.n();
        if ((wVarN != null ? wVarN.f332490o : null) == c0.Measuring) {
            wVar.f332501z.f332431c = true;
        } else {
            w wVarN2 = wVar.n();
            if ((wVarN2 != null ? wVarN2.f332490o : null) == c0.LayingOut) {
                wVar.f332501z.f332432d = true;
            }
        }
        this.f332442o = true;
        int iE = this.f332439i.e(alignmentLine);
        this.f332442o = false;
        return iE;
    }

    @Override // o2.m1, o2.t
    public Object g() {
        return this.f332446s;
    }

    @Override // o2.t
    public int h(int i16) {
        N();
        return this.f332439i.h(i16);
    }

    @Override // o2.t
    public int j(int i16) {
        N();
        return this.f332439i.j(i16);
    }

    @Override // o2.t
    public int m(int i16) {
        N();
        return this.f332439i.m(i16);
    }

    @Override // o2.t
    public int o(int i16) {
        N();
        return this.f332439i.o(i16);
    }

    @Override // o2.q0
    public o2.m1 p(long j16) {
        e0 e0Var;
        w wVar = this.f332438h;
        w wVarN = wVar.n();
        e0 e0Var2 = e0.NotUsed;
        if (wVarN != null) {
            if (!(wVar.E == e0Var2 || wVar.H)) {
                throw new IllegalStateException(("measure() may not be called multiple times on the same Measurable. Current state " + wVar.E + ". Parent state " + wVarN.f332490o + '.').toString());
            }
            int iOrdinal = wVarN.f332490o.ordinal();
            if (iOrdinal == 0) {
                e0Var = e0.InMeasureBlock;
            } else {
                if (iOrdinal != 1) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block.Parents state is " + wVarN.f332490o);
                }
                e0Var = e0.InLayoutBlock;
            }
            wVar.getClass();
            wVar.E = e0Var;
        } else {
            wVar.getClass();
            wVar.E = e0Var2;
        }
        O(j16);
        return this;
    }

    @Override // o2.m1
    public int w() {
        return this.f332439i.w();
    }

    @Override // o2.m1
    public int x() {
        return this.f332439i.x();
    }

    @Override // o2.m1
    public void y(long j16, float f16, di5.l lVar) {
        this.f332443p = j16;
        this.f332445r = f16;
        this.f332444q = lVar;
        c1 c1Var = this.f332439i;
        c1 c1Var2 = c1Var.f332355i;
        if (c1Var2 != null && c1Var2.f332366w) {
            o2.k1 k1Var = o2.l1.f316007a;
            if (lVar == null) {
                k1Var.c(c1Var, j16, f16);
                return;
            } else {
                k1Var.i(c1Var, j16, f16, lVar);
                return;
            }
        }
        this.f332441n = true;
        w wVar = this.f332438h;
        wVar.f332501z.f332435g = false;
        w1 snapshotObserver = q0.a(wVar).getSnapshotObserver();
        m1 m1Var = new m1(this, j16, f16, lVar);
        snapshotObserver.getClass();
        snapshotObserver.a(wVar, snapshotObserver.f332512d, m1Var);
    }
}
