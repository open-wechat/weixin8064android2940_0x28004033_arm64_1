package q2;

import androidx.compose.ui.platform.AndroidComposeView;

/* loaded from: classes12.dex */
public final class j1 implements di5.a {

    /* renamed from: d */
    public final w f332407d;

    /* renamed from: e */
    public final p2.d f332408e;

    /* renamed from: f */
    public j1 f332409f;

    /* renamed from: g */
    public j1 f332410g;

    /* renamed from: h */
    public boolean f332411h;

    /* renamed from: i */
    public final k1.i f332412i;

    public j1(w layoutNode, p2.d modifier) {
        kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
        kotlin.jvm.internal.o.g(modifier, "modifier");
        this.f332407d = layoutNode;
        this.f332408e = modifier;
        this.f332412i = new k1.i(new i1[16], 0);
    }

    public final void a() {
        this.f332411h = false;
        k1.i iVar = this.f332412i;
        int i16 = iVar.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVar.f285540d;
            int i17 = 0;
            do {
                i1 i1Var = (i1) objArr[i17];
                i1Var.f332402e.N(i1.f332400h);
                i1Var.f332404g = false;
                i17++;
            } while (i17 < i16);
        }
        e(this.f332408e.getKey(), false);
    }

    public final p2.d d(p2.a local) {
        j1 j1Var;
        p2.d dVarD;
        kotlin.jvm.internal.o.g(local, "local");
        p2.d dVar = this.f332408e;
        if (kotlin.jvm.internal.o.b(dVar.getKey(), local)) {
            return dVar;
        }
        j1 j1Var2 = this.f332410g;
        if (j1Var2 != null && (dVarD = j1Var2.d(local)) != null) {
            return dVarD;
        }
        w wVarN = this.f332407d.n();
        if (wVarN == null || (j1Var = wVarN.Q) == null) {
            return null;
        }
        return j1Var.d(local);
    }

    public final void e(p2.a local, boolean z16) {
        oh5.f0 f0Var;
        k1.i iVarR;
        int i16;
        r1 r1Var;
        if (z16 && kotlin.jvm.internal.o.b(this.f332408e.getKey(), local)) {
            return;
        }
        k1.i iVar = this.f332412i;
        int i17 = iVar.f285542f;
        int i18 = 0;
        if (i17 > 0) {
            Object[] objArr = iVar.f285540d;
            int i19 = 0;
            do {
                i1 i1Var = (i1) objArr[i19];
                i1Var.getClass();
                kotlin.jvm.internal.o.g(local, "local");
                if (i1Var.f332403f.f(local) && (r1Var = i1Var.f332401d.f332407d.f332488m) != null) {
                    ((AndroidComposeView) r1Var).r(i1Var);
                }
                i19++;
            } while (i19 < i17);
        }
        j1 j1Var = this.f332409f;
        if (j1Var != null) {
            j1Var.e(local, true);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var != null || (i16 = (iVarR = this.f332407d.r()).f285542f) <= 0) {
            return;
        }
        Object[] objArr2 = iVarR.f285540d;
        do {
            ((w) objArr2[i18]).P.e(local, true);
            i18++;
        } while (i18 < i16);
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f332411h) {
            e(this.f332408e.getKey(), false);
        }
        return oh5.f0.f319900a;
    }
}
