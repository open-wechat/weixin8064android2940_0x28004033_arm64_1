package f1;

/* loaded from: classes12.dex */
public abstract class r4 {
    public static final z1.g a(i3.f fVar, int i16, c3.r0 r0Var, w2.k1 k1Var, boolean z16, int i17) {
        z1.g gVarC;
        if (k1Var != null) {
            ((c3.t) r0Var.f19334b).getClass();
            gVarC = k1Var.c(i16);
        } else {
            gVarC = z1.g.f441012e;
        }
        int iJ = fVar.J(q3.f225257a);
        float f16 = gVarC.f441013a;
        return new z1.g(z16 ? (i17 - f16) - iJ : f16, gVarC.f441014b, z16 ? i17 - f16 : iJ + f16, gVarC.f441016d);
    }
}
