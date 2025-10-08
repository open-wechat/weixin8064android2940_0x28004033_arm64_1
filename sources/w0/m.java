package w0;

import j1.e4;

/* loaded from: classes12.dex */
public abstract class m {
    public static final void a(v1.t modifier, di5.l onDraw, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(modifier, "modifier");
        kotlin.jvm.internal.o.g(onDraw, "onDraw");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-932836462);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(modifier) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(onDraw) ? 32 : 16;
        }
        if ((i17 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            z0.e3.a(x1.j.a(modifier, onDraw), y0Var, 0);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new l(modifier, onDraw, i16);
    }
}
