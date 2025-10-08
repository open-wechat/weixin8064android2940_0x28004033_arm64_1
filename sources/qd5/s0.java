package qd5;

/* loaded from: classes15.dex */
public class s0 implements pd5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gd5.r f335784a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f335785b;

    public s0(t0 t0Var, gd5.r rVar) {
        this.f335785b = t0Var;
        this.f335784a = rVar;
    }

    @Override // pd5.b
    public void a(Object obj) {
        t0 t0Var = this.f335785b;
        t0Var.h(t0Var.f335787c, 0);
        boolean z16 = ((pd5.d) obj).f326686a;
        gd5.h.c("Soter.TaskPrepareAuthKey", "soter: auth key upload result: %b", Boolean.valueOf(z16));
        if (z16) {
            t0Var.b(new ld5.c(0, this.f335784a));
        } else {
            dd5.a.s(t0Var.f335787c, false);
            t0Var.b(new ld5.c(1004, String.format("upload auth key: %s failed", t0Var.f335787c)));
        }
    }
}
