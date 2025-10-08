package g1;

import androidx.compose.ui.platform.c4;
import androidx.compose.ui.platform.e4;
import f1.c5;
import f1.d5;
import f1.l3;
import f1.u1;
import j1.p4;
import j1.u2;

/* loaded from: classes12.dex */
public final class r0 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y0 f234878a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f234879b;

    public r0(y0 y0Var, boolean z16) {
        this.f234878a = y0Var;
        this.f234879b = z16;
    }

    @Override // f1.l3
    public void a(long j16) {
        boolean z16 = this.f234879b;
        u1 u1Var = z16 ? u1.SelectionStart : u1.SelectionEnd;
        y0 y0Var = this.f234878a;
        y0.b(y0Var, u1Var);
        y0.a(y0Var, new z1.e(y.a(y0Var.i(z16))));
    }

    @Override // f1.l3
    public void b(long j16) {
        d5 d5Var;
        w2.k1 k1Var;
        int iL;
        int iL2;
        y0 y0Var = this.f234878a;
        long jF = z1.e.f(y0Var.f234907m, j16);
        y0Var.f234907m = jF;
        c5 c5Var = y0Var.f234898d;
        if (c5Var != null && (d5Var = c5Var.f224979g) != null && (k1Var = d5Var.f225005a) != null) {
            boolean z16 = this.f234879b;
            z1.e eVar = new z1.e(z1.e.f(y0Var.f234905k, jF));
            u2 u2Var = y0Var.f234909o;
            ((p4) u2Var).setValue(eVar);
            if (z16) {
                z1.e eVar2 = (z1.e) ((p4) u2Var).getValue();
                kotlin.jvm.internal.o.d(eVar2);
                iL = k1Var.l(eVar2.f441011a);
            } else {
                c3.v vVar = y0Var.f234896b;
                long j17 = y0Var.j().f19283b;
                int i16 = w2.m1.f388579c;
                ((c3.t) vVar).getClass();
                iL = (int) (j17 >> 32);
            }
            if (z16) {
                c3.v vVar2 = y0Var.f234896b;
                int iC = w2.m1.c(y0Var.j().f19283b);
                ((c3.t) vVar2).getClass();
                iL2 = iC;
            } else {
                z1.e eVar3 = (z1.e) ((p4) u2Var).getValue();
                kotlin.jvm.internal.o.d(eVar3);
                iL2 = k1Var.l(eVar3.f441011a);
            }
            y0.c(y0Var, y0Var.j(), iL, iL2, z16, u.f234883b);
        }
        c5 c5Var2 = y0Var.f234898d;
        if (c5Var2 == null) {
            return;
        }
        c5Var2.f224981i = false;
    }

    @Override // f1.l3
    public void c(long j16) {
        y0 y0Var = this.f234878a;
        boolean z16 = this.f234879b;
        y0Var.f234905k = y.a(y0Var.i(z16));
        y0.a(y0Var, new z1.e(y0Var.f234905k));
        int i16 = z1.e.f441010e;
        y0Var.f234907m = z1.e.f441007b;
        y0.b(y0Var, z16 ? u1.SelectionStart : u1.SelectionEnd);
        c5 c5Var = y0Var.f234898d;
        if (c5Var == null) {
            return;
        }
        c5Var.f224981i = false;
    }

    @Override // f1.l3
    public void d() {
        y0 y0Var = this.f234878a;
        y0.b(y0Var, null);
        y0.a(y0Var, null);
    }

    @Override // f1.l3
    public void onCancel() {
    }

    @Override // f1.l3
    public void onStop() {
        y0 y0Var = this.f234878a;
        y0.b(y0Var, null);
        y0.a(y0Var, null);
        c5 c5Var = y0Var.f234898d;
        if (c5Var != null) {
            c5Var.f224981i = true;
        }
        c4 c4Var = y0Var.f234901g;
        if ((c4Var != null ? ((androidx.compose.ui.platform.c1) c4Var).f6212d : null) == e4.Hidden) {
            y0Var.n();
        }
    }
}
