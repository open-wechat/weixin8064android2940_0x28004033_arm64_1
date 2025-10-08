package t8;

/* loaded from: classes15.dex */
public final class a0 implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f362079a;

    /* renamed from: b, reason: collision with root package name */
    public final int f362080b;

    /* renamed from: c, reason: collision with root package name */
    public int f362081c;

    public a0(f0 f0Var, int i16) {
        j9.a.a(i16 > 0);
        this.f362079a = f0Var;
        this.f362080b = i16;
    }

    @Override // t8.f0
    public void a() {
        this.f362079a.a();
    }

    @Override // t8.f0
    public c0 b(e0 e0Var, h9.b bVar) {
        int i16 = this.f362080b;
        f0 f0Var = this.f362079a;
        return i16 != Integer.MAX_VALUE ? f0Var.b(new e0(e0Var.f362130a % this.f362081c, -1, -1), bVar) : f0Var.b(e0Var, bVar);
    }

    @Override // t8.f0
    public void c(c8.i iVar, boolean z16, d0 d0Var) {
        this.f362079a.c(iVar, false, new x(this, d0Var));
    }

    @Override // t8.f0
    public void d(c0 c0Var) {
        this.f362079a.d(c0Var);
    }

    @Override // t8.f0
    public void e() {
        this.f362079a.e();
    }
}
