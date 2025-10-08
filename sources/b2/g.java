package b2;

/* loaded from: classes10.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g f11155d = new g();

    public g() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        double d16 = dDoubleValue < 0.0d ? -dDoubleValue : dDoubleValue;
        return Double.valueOf(Math.copySign(d16 >= 0.04045d ? Math.pow((0.9478672985781991d * d16) + 0.05213270142180095d, 2.4d) : d16 * 0.07739938080495357d, dDoubleValue));
    }
}
