package t8;

/* loaded from: classes15.dex */
public final class y extends c8.l0 {

    /* renamed from: b, reason: collision with root package name */
    public final c8.l0 f362258b;

    public y(c8.l0 l0Var) {
        this.f362258b = l0Var;
    }

    @Override // c8.l0
    public int a(Object obj) {
        return this.f362258b.a(obj);
    }

    @Override // c8.l0
    public int c(int i16, int i17) {
        int iC = this.f362258b.c(i16, i17);
        if (iC == -1) {
            return 0;
        }
        return iC;
    }

    @Override // c8.l0
    public c8.j0 e(int i16, c8.j0 j0Var, boolean z16) {
        return this.f362258b.e(i16, j0Var, z16);
    }

    @Override // c8.l0
    public int f() {
        return this.f362258b.f();
    }

    @Override // c8.l0
    public c8.k0 i(int i16, c8.k0 k0Var, boolean z16, long j16) {
        return this.f362258b.i(i16, k0Var, z16, j16);
    }

    @Override // c8.l0
    public int j() {
        return this.f362258b.j();
    }
}
