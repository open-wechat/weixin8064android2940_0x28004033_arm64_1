package o2;

/* loaded from: classes12.dex */
public abstract class a0 {
    public static final z1.g a(z zVar) {
        kotlin.jvm.internal.o.g(zVar, "<this>");
        q2.c1 c1Var = (q2.c1) zVar;
        z zVarF0 = c1Var.f0();
        if (zVarF0 != null) {
            return y.a(zVarF0, zVar, false, 2, null);
        }
        long j16 = c1Var.f316014f;
        return new z1.g(0.0f, 0.0f, (int) (j16 >> 32), i3.q.b(j16));
    }

    public static final z1.g b(z zVar) {
        kotlin.jvm.internal.o.g(zVar, "<this>");
        return y.a(c(zVar), zVar, false, 2, null);
    }

    public static final z c(z zVar) {
        z zVar2;
        kotlin.jvm.internal.o.g(zVar, "<this>");
        z zVarF0 = ((q2.c1) zVar).f0();
        while (true) {
            z zVar3 = zVarF0;
            zVar2 = zVar;
            zVar = zVar3;
            if (zVar == null) {
                break;
            }
            zVarF0 = ((q2.c1) zVar).f0();
        }
        q2.c1 c1Var = zVar2 instanceof q2.c1 ? (q2.c1) zVar2 : null;
        if (c1Var == null) {
            return zVar2;
        }
        q2.c1 c1Var2 = c1Var.f332355i;
        while (true) {
            q2.c1 c1Var3 = c1Var2;
            q2.c1 c1Var4 = c1Var;
            c1Var = c1Var3;
            if (c1Var == null) {
                return c1Var4;
            }
            c1Var2 = c1Var.f332355i;
        }
    }

    public static final long d(z zVar) {
        kotlin.jvm.internal.o.g(zVar, "<this>");
        int i16 = z1.e.f441010e;
        return ((q2.c1) zVar).q0(z1.e.f441007b);
    }
}
