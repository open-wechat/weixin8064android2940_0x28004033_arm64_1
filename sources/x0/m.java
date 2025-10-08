package x0;

/* loaded from: classes12.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f418858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2 f418859e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f418860f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(kotlin.jvm.internal.e0 e0Var, p2 p2Var, kotlin.jvm.internal.e0 e0Var2) {
        super(1);
        this.f418858d = e0Var;
        this.f418859e = p2Var;
        this.f418860f = e0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0.n animateDecay = (v0.n) obj;
        kotlin.jvm.internal.o.g(animateDecay, "$this$animateDecay");
        float fFloatValue = ((Number) animateDecay.b()).floatValue();
        kotlin.jvm.internal.e0 e0Var = this.f418858d;
        float f16 = fFloatValue - e0Var.f292774d;
        float fA = this.f418859e.a(f16);
        e0Var.f292774d = ((Number) animateDecay.b()).floatValue();
        this.f418860f.f292774d = ((Number) animateDecay.c()).floatValue();
        if (Math.abs(f16 - fA) > 0.5f) {
            animateDecay.a();
        }
        return oh5.f0.f319900a;
    }
}
