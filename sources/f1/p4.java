package f1;

/* loaded from: classes12.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u4 f225239d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(u4 u4Var) {
        super(1);
        this.f225239d = u4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        u4 u4Var = this.f225239d;
        float fA = u4Var.a() + fFloatValue;
        j1.u2 u2Var = u4Var.f225323b;
        if (fA > ((Number) ((j1.p4) u2Var).getValue()).floatValue()) {
            fFloatValue = ((Number) ((j1.p4) u2Var).getValue()).floatValue() - u4Var.a();
        } else if (fA < 0.0f) {
            fFloatValue = -u4Var.a();
        }
        float fA2 = u4Var.a() + fFloatValue;
        ((j1.p4) u4Var.f225322a).setValue(Float.valueOf(fA2));
        return Float.valueOf(fFloatValue);
    }
}
