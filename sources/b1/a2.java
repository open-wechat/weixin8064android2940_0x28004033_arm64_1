package b1;

/* loaded from: classes12.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f10593d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(r1 r1Var) {
        super(0);
        this.f10593d = r1Var;
    }

    @Override // di5.a
    public Object invoke() {
        r1 r1Var = this.f10593d;
        return Float.valueOf(r1Var.d() + (r1Var.e() / 100000.0f));
    }
}
