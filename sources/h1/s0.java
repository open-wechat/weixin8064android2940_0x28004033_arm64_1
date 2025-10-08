package h1;

/* loaded from: classes12.dex */
public abstract class s0 {
    public static final void a(di5.p content, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(content, "content");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1322912246);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(content) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var.v()) {
            y0Var.O();
        } else {
            content.invoke(y0Var, Integer.valueOf(i17 & 14));
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new r0(content, i16);
    }
}
