package fl0;

import android.os.Build;

/* loaded from: classes11.dex */
public final class l4 extends nh.d1 {

    /* renamed from: b */
    public final /* synthetic */ o4 f231110b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(o4 o4Var, xg.f0 f0Var) {
        super(f0Var, "shell");
        this.f231110b = o4Var;
    }

    @Override // nh.d1
    public void a() {
        f(this.f231110b.f231132a);
        b(true, false);
        c();
        e();
        g(r0.f231133b * 1000);
        yg.c1 c1Var = this.f311236a;
        c1Var.H(yg.w1.class, r0.f231133b * 1000);
        c1Var.H(yg.l3.class, r0.f231133b * 1000);
        c1Var.F(vg.b.class);
        c1Var.H(yg.r1.class, r0.f231133b * 1000);
        c1Var.H(vg.c.class, r0.f231133b * 1000);
        c1Var.H(yg.t1.class, r0.f231133b * 1000);
        if (Build.VERSION.SDK_INT >= 29) {
            c1Var.H(yg.c2.class, r0.f231133b * 1000);
        }
        if (wi.h.f392171a) {
            c1Var.H(nh.l.class, r0.f231133b * 1000);
        }
    }
}
