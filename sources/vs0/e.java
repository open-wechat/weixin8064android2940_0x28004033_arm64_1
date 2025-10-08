package vs0;

import x0.p2;

/* loaded from: classes12.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f385727d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2 f385728e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f385729f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(kotlin.jvm.internal.e0 e0Var, p2 p2Var, kotlin.jvm.internal.e0 e0Var2) {
        super(1);
        this.f385727d = e0Var;
        this.f385728e = p2Var;
        this.f385729f = e0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0.n animateDecay = (v0.n) obj;
        kotlin.jvm.internal.o.g(animateDecay, "$this$animateDecay");
        float fFloatValue = ((Number) animateDecay.b()).floatValue();
        kotlin.jvm.internal.e0 e0Var = this.f385727d;
        float f16 = fFloatValue - e0Var.f292774d;
        float fA = this.f385728e.a(f16);
        e0Var.f292774d = ((Number) animateDecay.b()).floatValue();
        this.f385729f.f292774d = ((Number) animateDecay.c()).floatValue();
        if (Math.abs(f16 - fA) > 0.5f) {
            animateDecay.a();
        }
        return oh5.f0.f319900a;
    }
}
