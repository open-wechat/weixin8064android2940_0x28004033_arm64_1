package dq;

/* loaded from: classes10.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t0 f215391d;

    /* renamed from: e */
    public final /* synthetic */ k0 f215392e;

    /* renamed from: f */
    public final /* synthetic */ androidx.recyclerview.widget.c0 f215393f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(t0 t0Var, k0 k0Var, androidx.recyclerview.widget.c0 c0Var) {
        super(0);
        this.f215391d = t0Var;
        this.f215392e = k0Var;
        this.f215393f = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        t0 t0Var = this.f215391d;
        o0 o0Var = t0Var.f215398c;
        if (o0Var != null) {
            o0Var.b(this.f215392e);
        }
        this.f215393f.a(new q0(t0Var));
        t0Var.f215397b = false;
        if (t0Var.f215396a) {
            t0Var.f215396a = false;
            t0Var.e();
        }
        return oh5.f0.f319900a;
    }
}
