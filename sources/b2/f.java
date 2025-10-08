package b2;

/* loaded from: classes10.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final f f11154d = new f();

    public f() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        double d16;
        double dDoubleValue = ((Number) obj).doubleValue();
        double dPow = dDoubleValue < 0.0d ? -dDoubleValue : dDoubleValue;
        if (dPow >= 0.0031308049535603718d) {
            dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
            d16 = 0.9478672985781991d;
        } else {
            d16 = 0.07739938080495357d;
        }
        return Double.valueOf(Math.copySign(dPow / d16, dDoubleValue));
    }
}
