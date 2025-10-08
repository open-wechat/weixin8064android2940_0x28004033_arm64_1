package f1;

/* loaded from: classes12.dex */
public abstract class e0 {
    public static final void a(g1.y0 manager, di5.p content, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(manager, "manager");
        kotlin.jvm.internal.o.g(content, "content");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1985516685);
        if ((i16 & 112) == 0) {
            i17 = (y0Var.e(content) ? 32 : 16) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 81) == 16 && y0Var.v()) {
            y0Var.O();
        } else {
            content.invoke(y0Var, Integer.valueOf((i17 >> 3) & 14));
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new d0(manager, content, i16);
    }
}
