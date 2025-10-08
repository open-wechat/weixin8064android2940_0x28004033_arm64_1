package q2;

import j1.r4;
import j1.u2;

/* loaded from: classes12.dex */
public final class e1 extends c1 {

    /* renamed from: J, reason: collision with root package name */
    public static final a2.n0 f332385J;
    public c1 F;
    public o2.h0 G;
    public boolean H;
    public u2 I;

    static {
        a2.g gVar = new a2.g();
        int i16 = a2.y.f778k;
        gVar.e(a2.y.f775h);
        gVar.k(1.0f);
        gVar.l(1);
        f332385J = gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(c1 wrapped, o2.h0 modifier) {
        super(wrapped.f332354h);
        kotlin.jvm.internal.o.g(wrapped, "wrapped");
        kotlin.jvm.internal.o.g(modifier, "modifier");
        this.F = wrapped;
        this.G = modifier;
    }

    public final o2.h0 D0() {
        u2 u2VarC = this.I;
        if (u2VarC == null) {
            u2VarC = r4.c(this.G, null, 2, null);
        }
        this.I = u2VarC;
        return (o2.h0) u2VarC.getValue();
    }

    public void E0() {
        o1 o1Var = this.B;
        if (o1Var != null) {
            o1Var.invalidate();
        }
        this.F.f332355i = this;
    }

    @Override // q2.c1
    public int P(o2.a alignmentLine) {
        kotlin.jvm.internal.o.g(alignmentLine, "alignmentLine");
        if (b0().c().containsKey(alignmentLine)) {
            Integer num = (Integer) b0().c().get(alignmentLine);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iE = this.F.e(alignmentLine);
        if (iE == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        this.f332366w = true;
        y(this.f332364u, this.f332365v, this.f332357n);
        this.f332366w = false;
        return iE + (alignmentLine instanceof o2.s ? i3.m.b(this.F.f332364u) : (int) (this.F.f332364u >> 32));
    }

    @Override // q2.c1
    public o2.w0 c0() {
        return this.F.c0();
    }

    @Override // q2.c1
    public c1 g0() {
        return this.F;
    }

    @Override // o2.t
    public int h(int i16) {
        return D0().e(c0(), this.F, i16);
    }

    @Override // o2.t
    public int j(int i16) {
        return D0().g(c0(), this.F, i16);
    }

    @Override // o2.t
    public int m(int i16) {
        return D0().B(c0(), this.F, i16);
    }

    @Override // o2.t
    public int o(int i16) {
        return D0().L(c0(), this.F, i16);
    }

    @Override // o2.q0
    public o2.m1 p(long j16) {
        L(j16);
        x0(this.G.q(c0(), this.F, j16));
        o1 o1Var = this.B;
        if (o1Var != null) {
            o1Var.e(this.f316014f);
        }
        t0();
        return this;
    }

    @Override // q2.c1
    public void u0() {
        super.u0();
        u2 u2Var = this.I;
        if (u2Var == null) {
            return;
        }
        u2Var.setValue(this.G);
    }

    @Override // q2.c1
    public void v0(a2.u canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        this.F.X(canvas);
        if (q0.a(this.f332354h).getShowLayoutBounds()) {
            Y(canvas, f332385J);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    @Override // q2.c1, o2.m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y(long r1, float r3, di5.l r4) {
        /*
            r0 = this;
            super.y(r1, r3, r4)
            q2.c1 r1 = r0.f332355i
            if (r1 == 0) goto Ld
            boolean r1 = r1.f332366w
            r2 = 1
            if (r1 != r2) goto Ld
            goto Le
        Ld:
            r2 = 0
        Le:
            if (r2 == 0) goto L11
            return
        L11:
            q2.p0[] r1 = r0.f332368y
            r2 = 4
            r1 = r1[r2]
        L16:
            if (r1 == 0) goto L25
            r2 = r1
            q2.a2 r2 = (q2.a2) r2
            v1.t r2 = r2.f332454e
            o2.g1 r2 = (o2.g1) r2
            r2.h(r0)
            q2.p0 r1 = r1.f332455f
            goto L16
        L25:
            long r1 = r0.f316014f
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            o2.w0 r2 = r0.c0()
            i3.s r2 = r2.getLayoutDirection()
            int r3 = o2.l1.f316009c
            i3.s r4 = o2.l1.f316008b
            o2.l1.f316009c = r1
            o2.l1.f316008b = r2
            o2.t0 r1 = r0.b0()
            r1.e()
            o2.l1.f316009c = r3
            o2.l1.f316008b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.e1.y(long, float, di5.l):void");
    }
}
