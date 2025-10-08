package ep0;

/* loaded from: classes6.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g0 f222578d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(g0 g0Var) {
        super(0);
        this.f222578d = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        g0 g0Var = this.f222578d;
        g0Var.p4().requestLayout();
        g0Var.p4().post(new z(g0Var));
        return oh5.f0.f319900a;
    }
}
