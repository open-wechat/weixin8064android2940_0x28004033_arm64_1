package q2;

/* loaded from: classes12.dex */
public final class x1 extends p0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(c1 layoutNodeWrapper, l2.z modifier) {
        super(layoutNodeWrapper, modifier);
        kotlin.jvm.internal.o.g(layoutNodeWrapper, "layoutNodeWrapper");
        kotlin.jvm.internal.o.g(modifier, "modifier");
    }

    @Override // q2.p0
    public void a() {
        this.f332456g = true;
        v1.t tVar = this.f332454e;
        ((l2.z) tVar).O().f295283d = this.f332453d;
        ((l2.z) tVar).O().f295284e = true;
    }

    @Override // q2.p0
    public void b() {
        this.f332456g = false;
        ((l2.z) this.f332454e).O().f295284e = false;
    }

    public final boolean c() {
        l2.y yVarO = ((l2.z) this.f332454e).O();
        yVarO.getClass();
        if (!(yVarO instanceof l2.f0)) {
            x1 x1Var = (x1) this.f332455f;
            if (!(x1Var != null ? x1Var.c() : false)) {
                return false;
            }
        }
        return true;
    }
}
