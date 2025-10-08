package t8;

/* loaded from: classes15.dex */
public class x implements d0 {

    /* renamed from: d */
    public final /* synthetic */ d0 f362256d;

    /* renamed from: e */
    public final /* synthetic */ a0 f362257e;

    public x(a0 a0Var, d0 d0Var) {
        this.f362257e = a0Var;
        this.f362256d = d0Var;
    }

    @Override // t8.d0
    public void a(c8.l0 l0Var, Object obj) {
        int iF = l0Var.f();
        a0 a0Var = this.f362257e;
        a0Var.f362081c = iF;
        int i16 = a0Var.f362080b;
        this.f362256d.a(i16 != Integer.MAX_VALUE ? new z(l0Var, i16) : new y(l0Var), obj);
    }
}
