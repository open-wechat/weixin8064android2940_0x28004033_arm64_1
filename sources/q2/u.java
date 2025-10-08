package q2;

import java.util.HashMap;

/* loaded from: classes12.dex */
public final class u extends c1 implements i3.f {
    public static final a2.n0 G;
    public final /* synthetic */ o2.w0 F;

    static {
        a2.g gVar = new a2.g();
        int i16 = a2.y.f778k;
        gVar.e(a2.y.f774g);
        gVar.k(1.0f);
        gVar.l(1);
        G = gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w layoutNode) {
        super(layoutNode);
        kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
        this.F = layoutNode.f332498w;
    }

    @Override // i3.f
    public long A(long j16) {
        return this.F.A(j16);
    }

    @Override // i3.f
    public long D(float f16) {
        return this.F.D(f16);
    }

    @Override // i3.f
    public int J(float f16) {
        return this.F.J(f16);
    }

    @Override // i3.f
    public float M(long j16) {
        return this.F.M(j16);
    }

    @Override // q2.c1
    public int P(o2.a alignmentLine) {
        kotlin.jvm.internal.o.g(alignmentLine, "alignmentLine");
        w wVar = this.f332354h;
        boolean z16 = wVar.f332481J.f332442o;
        n0 n0Var = wVar.f332501z;
        if (!z16) {
            if (wVar.f332490o == c0.Measuring) {
                n0Var.f332434f = true;
                if (n0Var.f332430b) {
                    wVar.Y = true;
                }
            } else {
                n0Var.f332435g = true;
            }
        }
        wVar.y();
        Integer num = (Integer) ((HashMap) n0Var.f332437i).get(alignmentLine);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // i3.f
    public float Q(float f16) {
        return this.F.Q(f16);
    }

    @Override // q2.c1
    public o2.w0 c0() {
        return this.f332354h.f332498w;
    }

    @Override // i3.f
    public long d(long j16) {
        return this.F.d(j16);
    }

    @Override // i3.f
    public float getDensity() {
        return this.F.getDensity();
    }

    @Override // i3.f
    public float getFontScale() {
        return this.F.getFontScale();
    }

    @Override // o2.t
    public int h(int i16) {
        v vVar = this.f332354h.f332496u;
        o2.s0 s0VarA = vVar.a();
        w wVar = vVar.f332472a;
        return s0VarA.c(wVar.f332498w, wVar.k(), i16);
    }

    @Override // o2.t
    public int j(int i16) {
        v vVar = this.f332354h.f332496u;
        o2.s0 s0VarA = vVar.a();
        w wVar = vVar.f332472a;
        return s0VarA.d(wVar.f332498w, wVar.k(), i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c9 A[ADDED_TO_REGION, EDGE_INSN: B:58:0x00c9->B:56:0x00c9 BREAK  A[LOOP:0: B:32:0x006d->B:55:0x00c5], REMOVE, SYNTHETIC] */
    @Override // q2.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k0(q2.v0 r19, long r20, q2.s r22, boolean r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.u.k0(q2.v0, long, q2.s, boolean, boolean):void");
    }

    @Override // o2.t
    public int m(int i16) {
        v vVar = this.f332354h.f332496u;
        o2.s0 s0VarA = vVar.a();
        w wVar = vVar.f332472a;
        return s0VarA.a(wVar.f332498w, wVar.k(), i16);
    }

    @Override // o2.t
    public int o(int i16) {
        v vVar = this.f332354h.f332496u;
        o2.s0 s0VarA = vVar.a();
        w wVar = vVar.f332472a;
        return s0VarA.e(wVar.f332498w, wVar.k(), i16);
    }

    @Override // o2.q0
    public o2.m1 p(long j16) {
        L(j16);
        w wVar = this.f332354h;
        k1.i iVarR = wVar.r();
        int i16 = iVarR.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVarR.f285540d;
            int i17 = 0;
            do {
                w wVar2 = (w) objArr[i17];
                e0 e0Var = e0.NotUsed;
                wVar2.getClass();
                wVar2.E = e0Var;
                i17++;
            } while (i17 < i16);
        }
        o2.t0 measureResult = wVar.f332495t.b(wVar.f332498w, wVar.k(), j16);
        wVar.getClass();
        kotlin.jvm.internal.o.g(measureResult, "measureResult");
        wVar.I.x0(measureResult);
        t0();
        return this;
    }

    @Override // i3.f
    public float r(int i16) {
        return this.F.r(i16);
    }

    @Override // i3.f
    public float s(float f16) {
        return this.F.s(f16);
    }

    @Override // q2.c1
    public void v0(a2.u canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        w wVar = this.f332354h;
        r1 r1VarA = q0.a(wVar);
        k1.i iVarQ = wVar.q();
        int i16 = iVarQ.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVarQ.f285540d;
            int i17 = 0;
            do {
                w wVar2 = (w) objArr[i17];
                if (wVar2.A) {
                    wVar2.f(canvas);
                }
                i17++;
            } while (i17 < i16);
        }
        if (r1VarA.getShowLayoutBounds()) {
            Y(canvas, G);
        }
    }

    @Override // q2.c1, o2.m1
    public void y(long j16, float f16, di5.l lVar) {
        super.y(j16, f16, lVar);
        c1 c1Var = this.f332355i;
        if (c1Var != null && c1Var.f332366w) {
            return;
        }
        for (p0 p0Var = this.f332368y[4]; p0Var != null; p0Var = p0Var.f332455f) {
            ((o2.g1) ((a2) p0Var).f332454e).h(this);
        }
        w wVar = this.f332354h;
        w wVarN = wVar.n();
        c1 c1Var2 = wVar.I;
        float f17 = c1Var2.f332365v;
        c1 c1Var3 = wVar.f332481J.f332439i;
        while (!kotlin.jvm.internal.o.b(c1Var3, c1Var2)) {
            e1 e1Var = (e1) c1Var3;
            f17 += e1Var.f332365v;
            c1Var3 = e1Var.F;
        }
        if (!(f17 == wVar.K)) {
            wVar.K = f17;
            if (wVarN != null) {
                wVarN.D();
            }
            if (wVarN != null) {
                wVarN.u();
            }
        }
        if (!wVar.A) {
            if (wVarN != null) {
                wVarN.u();
            }
            wVar.z();
        }
        if (wVarN == null) {
            wVar.B = 0;
        } else if (!wVar.W && wVarN.f332490o == c0.LayingOut) {
            if (!(wVar.B == Integer.MAX_VALUE)) {
                throw new IllegalStateException("Place was called on a node which was placed already".toString());
            }
            int i16 = wVarN.D;
            wVar.B = i16;
            wVarN.D = i16 + 1;
        }
        wVar.y();
    }
}
