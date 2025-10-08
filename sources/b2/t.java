package b2;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f11198d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(double d16) {
        super(1);
        this.f11198d = d16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        if (dDoubleValue < 0.0d) {
            dDoubleValue = 0.0d;
        }
        return Double.valueOf(Math.pow(dDoubleValue, this.f11198d));
    }
}
