package g1;

import f1.c5;
import f1.d5;
import f1.l3;
import f1.u1;
import j1.p4;
import j1.u2;
import w2.n1;

/* loaded from: classes12.dex */
public final class q0 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y0 f234877a;

    public q0(y0 y0Var) {
        this.f234877a = y0Var;
    }

    @Override // f1.l3
    public void a(long j16) {
        u1 u1Var = u1.Cursor;
        y0 y0Var = this.f234877a;
        y0.b(y0Var, u1Var);
        y0.a(y0Var, new z1.e(y.a(y0Var.i(true))));
    }

    @Override // f1.l3
    public void b(long j16) {
        d5 d5Var;
        w2.k1 k1Var;
        y0 y0Var = this.f234877a;
        long jF = z1.e.f(y0Var.f234907m, j16);
        y0Var.f234907m = jF;
        c5 c5Var = y0Var.f234898d;
        if (c5Var == null || (d5Var = c5Var.f224979g) == null || (k1Var = d5Var.f225005a) == null) {
            return;
        }
        z1.e eVar = new z1.e(z1.e.f(y0Var.f234905k, jF));
        u2 u2Var = y0Var.f234909o;
        ((p4) u2Var).setValue(eVar);
        z1.e eVar2 = (z1.e) ((p4) u2Var).getValue();
        kotlin.jvm.internal.o.d(eVar2);
        int iL = k1Var.l(eVar2.f441011a);
        long jA = n1.a(iL, iL);
        if (w2.m1.a(jA, y0Var.j().f19283b)) {
            return;
        }
        g2.a aVar = y0Var.f234902h;
        if (aVar != null) {
            ((g2.b) aVar).a(9);
        }
        y0Var.f234897c.invoke(y0Var.e(y0Var.j().f19282a, jA));
    }

    @Override // f1.l3
    public void c(long j16) {
        y0 y0Var = this.f234877a;
        y0Var.f234905k = y.a(y0Var.i(true));
        y0.a(y0Var, new z1.e(y0Var.f234905k));
        int i16 = z1.e.f441010e;
        y0Var.f234907m = z1.e.f441007b;
        y0.b(y0Var, u1.Cursor);
    }

    @Override // f1.l3
    public void d() {
        y0 y0Var = this.f234877a;
        y0.b(y0Var, null);
        y0.a(y0Var, null);
    }

    @Override // f1.l3
    public void onCancel() {
    }

    @Override // f1.l3
    public void onStop() {
        y0 y0Var = this.f234877a;
        y0.b(y0Var, null);
        y0.a(y0Var, null);
    }
}
