package x0;

/* loaded from: classes12.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f418865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2 f418866e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(kotlin.jvm.internal.e0 e0Var, p2 p2Var) {
        super(2);
        this.f418865d = e0Var;
        this.f418866e = p2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        kotlin.jvm.internal.e0 e0Var = this.f418865d;
        float f16 = e0Var.f292774d;
        e0Var.f292774d = f16 + this.f418866e.a(fFloatValue - f16);
        return oh5.f0.f319900a;
    }
}
