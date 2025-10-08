package q52;

/* loaded from: classes6.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f333246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f333247e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(String str, u0 u0Var) {
        super(0);
        this.f333246d = str;
        this.f333247e = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str = u0.f333280t;
        boolean zB = kotlin.jvm.internal.o.b(this.f333246d, str);
        u0 u0Var = this.f333247e;
        if (zB) {
            if (!u0Var.f333296o) {
                u0.a(u0Var, "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/s6zCQ8q4oR2FpRXe");
            }
        } else if (!u0Var.f333295n) {
            u0.a(u0Var, str);
        }
        return oh5.f0.f319900a;
    }
}
