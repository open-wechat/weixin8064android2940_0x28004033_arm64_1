package jr2;

/* loaded from: classes12.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f283153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(k0 k0Var) {
        super(2);
        this.f283153d = k0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        di5.p pVar = this.f283153d.B;
        if (pVar != null) {
            ((e0) pVar).invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        return oh5.f0.f319900a;
    }
}
