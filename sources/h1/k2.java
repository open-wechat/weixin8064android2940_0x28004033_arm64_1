package h1;

/* loaded from: classes12.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0.u0 f257543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f257544e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(x0.u0 u0Var, kotlin.jvm.internal.e0 e0Var) {
        super(1);
        this.f257543d = u0Var;
        this.f257544e = e0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0.d animateTo = (v0.d) obj;
        kotlin.jvm.internal.o.g(animateTo, "$this$animateTo");
        float fFloatValue = ((Number) animateTo.c()).floatValue();
        kotlin.jvm.internal.e0 e0Var = this.f257544e;
        ((x0.j) this.f257543d).f418787a.f418808a.invoke(Float.valueOf(fFloatValue - e0Var.f292774d));
        e0Var.f292774d = ((Number) animateTo.c()).floatValue();
        return oh5.f0.f319900a;
    }
}
