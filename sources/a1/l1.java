package a1;

/* loaded from: classes12.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f260d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(f1 f1Var) {
        super(0);
        this.f260d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        f1 f1Var = this.f260d;
        return Float.valueOf(f1Var.d() + (f1Var.e() / 100000.0f));
    }
}
