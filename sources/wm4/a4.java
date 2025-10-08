package wm4;

/* loaded from: classes13.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f393695d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(k4 k4Var) {
        super(2);
        this.f393695d = k4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        k4 k4Var = this.f393695d;
        k4Var.f393832q[iIntValue] = iIntValue2;
        k4Var.E(iIntValue, iIntValue2);
        return oh5.f0.f319900a;
    }
}
