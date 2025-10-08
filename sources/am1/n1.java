package am1;

/* loaded from: classes8.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f4397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zl1.f f4398e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(p1 p1Var, zl1.f fVar) {
        super(0);
        this.f4397d = p1Var;
        this.f4398e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        b1 b1Var = this.f4397d.f4411b;
        if (b1Var != null) {
            b1Var.d(this.f4398e);
        }
        return oh5.f0.f319900a;
    }
}
