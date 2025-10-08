package am1;

/* loaded from: classes8.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f4355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4356e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(p1 p1Var, String str) {
        super(0);
        this.f4355d = p1Var;
        this.f4356e = str;
    }

    @Override // di5.a
    public Object invoke() {
        p1 p1Var = this.f4355d;
        p1Var.b().a(this.f4356e);
        b1 b1Var = p1Var.f4411b;
        if (b1Var != null) {
            b1Var.c(p1Var.b().f89253d);
        }
        return oh5.f0.f319900a;
    }
}
