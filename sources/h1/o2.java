package h1;

/* loaded from: classes12.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f257622d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(x2 x2Var) {
        super(1);
        this.f257622d = x2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        x2 x2Var = this.f257622d;
        float fFloatValue2 = ((Number) ((j1.p4) x2Var.f257882g).getValue()).floatValue() + fFloatValue;
        float fE = ji5.p.e(fFloatValue2, x2Var.f257886k, x2Var.f257887l);
        float f16 = fFloatValue2 - fE;
        o1 o1Var = (o1) ((j1.p4) x2Var.f257890o).getValue();
        float fSin = 0.0f;
        if (o1Var != null) {
            int i16 = (f16 > 0.0f ? 1 : (f16 == 0.0f ? 0 : -1));
            o1Var.getClass();
            if (!(0.0f == 0.0f)) {
                o1Var.getClass();
                fSin = (0.0f / 0.0f) * ((float) Math.sin((ji5.p.e(f16 / 0.0f, -1.0f, 1.0f) * 3.1415927f) / 2));
            }
        }
        ((j1.p4) x2Var.f257880e).setValue(Float.valueOf(fE + fSin));
        ((j1.p4) x2Var.f257881f).setValue(Float.valueOf(f16));
        ((j1.p4) x2Var.f257882g).setValue(Float.valueOf(fFloatValue2));
        return oh5.f0.f319900a;
    }
}
