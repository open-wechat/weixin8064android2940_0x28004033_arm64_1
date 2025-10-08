package v0;

import j1.d5;

/* loaded from: classes12.dex */
public abstract class z0 {
    public static final d5 a(v0 v0Var, float f16, float f17, o0 animationSpec, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.U(469472752);
        Float fValueOf = Float.valueOf(f16);
        Float fValueOf2 = Float.valueOf(f17);
        v2 v2Var = p3.f377572a;
        d5 d5VarB = b(v0Var, fValueOf, fValueOf2, p3.f377572a, animationSpec, y0Var, (i16 & 112) | 8 | (i16 & y61.h.CTRL_INDEX) | ((i16 << 3) & 57344));
        y0Var.o(false);
        return d5VarB;
    }

    public static final d5 b(v0 v0Var, Object obj, Object obj2, v2 typeConverter, o0 animationSpec, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        kotlin.jvm.internal.o.g(typeConverter, "typeConverter");
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.U(-1695411770);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i17 = j1.o.f275753a;
        if (objY == j1.n.f275719a) {
            objY = new p0(v0Var, obj, obj2, typeConverter, animationSpec);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        p0 p0Var = (p0) objY;
        j1.c2.g(new w0(obj, p0Var, obj2, animationSpec), y0Var, 0);
        j1.c2.a(p0Var, new y0(v0Var, p0Var), y0Var, 6);
        y0Var.o(false);
        return p0Var;
    }

    public static final v0 c(j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.U(-840193660);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i17 = j1.o.f275753a;
        if (objY == j1.n.f275719a) {
            objY = new v0();
            y0Var.g0(objY);
        }
        y0Var.o(false);
        v0 v0Var = (v0) objY;
        v0Var.a(y0Var, 8);
        y0Var.o(false);
        return v0Var;
    }
}
