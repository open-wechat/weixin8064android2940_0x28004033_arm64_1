package he2;

import android.animation.IntEvaluator;

/* loaded from: classes3.dex */
public final class m extends IntEvaluator {

    /* renamed from: a, reason: collision with root package name */
    public final di5.p f260854a;

    /* renamed from: b, reason: collision with root package name */
    public final int f260855b;

    /* renamed from: c, reason: collision with root package name */
    public final float f260856c;

    public m(int i16, int i17, di5.p pVar) {
        this.f260854a = pVar;
        int i18 = (i17 + i16) / i16;
        this.f260855b = i18;
        this.f260856c = 1 / i18;
    }

    public Integer a(float f16, int i16, int i17) {
        float f17 = this.f260856c;
        di5.p pVar = this.f260854a;
        if (f16 < f17) {
            if (pVar != null) {
                pVar.invoke(Float.valueOf(f16), Boolean.TRUE);
            }
            i17 = (int) (i16 + ((i17 - i16) * f16 * this.f260855b));
        } else if (pVar != null) {
            pVar.invoke(Float.valueOf(f16), Boolean.FALSE);
        }
        return Integer.valueOf(i17);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.animation.IntEvaluator
    public /* bridge */ /* synthetic */ Integer evaluate(float f16, Integer num, Integer num2) {
        return a(f16, num.intValue(), num2.intValue());
    }

    @Override // android.animation.TypeEvaluator
    public /* bridge */ /* synthetic */ Integer evaluate(float f16, Integer num, Integer num2) {
        return a(f16, num.intValue(), num2.intValue());
    }
}
