package q2;

/* loaded from: classes12.dex */
public final class s0 implements v0 {
    @Override // q2.v0
    public int a() {
        return 2;
    }

    @Override // q2.v0
    public Object b(p0 p0Var) {
        u2.m entity = (u2.m) p0Var;
        kotlin.jvm.internal.o.g(entity, "entity");
        return entity;
    }

    @Override // q2.v0
    public boolean c(p0 p0Var) {
        u2.m entity = (u2.m) p0Var;
        kotlin.jvm.internal.o.g(entity, "entity");
        return false;
    }

    @Override // q2.v0
    public boolean d(w parentLayoutNode) {
        u2.k kVarC;
        kotlin.jvm.internal.o.g(parentLayoutNode, "parentLayoutNode");
        u2.m mVarD = u2.y.d(parentLayoutNode);
        boolean z16 = false;
        if (mVarD != null && (kVarC = mVarD.c()) != null && kVarC.f369070f) {
            z16 = true;
        }
        return !z16;
    }

    @Override // q2.v0
    public void e(w layoutNode, long j16, s hitTestResult, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
        kotlin.jvm.internal.o.g(hitTestResult, "hitTestResult");
        n1 n1Var = layoutNode.f332481J;
        n1Var.f332439i.j0(c1.E, n1Var.f332439i.a0(j16), hitTestResult, true, z17);
    }
}
