package eb5;

/* loaded from: classes14.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a1 f220351d;

    /* renamed from: e */
    public final /* synthetic */ String f220352e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a1 a1Var, String str) {
        super(0);
        this.f220351d = a1Var;
        this.f220352e = str;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        a1 a1Var = this.f220351d;
        sb6.append(a1Var.f220152b);
        sb6.append(". ");
        sb6.append(this.f220352e);
        sb6.append(". animated end. transform=");
        sb6.append(wa5.w.c(a1Var.f220171u));
        sb6.append(", userTransform=");
        sb6.append(wa5.w.c(a1Var.f220170t));
        return sb6.toString();
    }
}
