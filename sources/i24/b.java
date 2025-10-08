package i24;

import android.animation.TypeEvaluator;

/* loaded from: classes3.dex */
public final class b implements TypeEvaluator {
    @Override // android.animation.TypeEvaluator
    public Object evaluate(float f16, Object startValue, Object endValue) {
        kotlin.jvm.internal.o.g(startValue, "startValue");
        kotlin.jvm.internal.o.g(endValue, "endValue");
        int iIntValue = ((Integer) startValue).intValue();
        float f17 = ((iIntValue >> 24) & 255) / 255.0f;
        int iIntValue2 = ((Integer) endValue).intValue();
        float fPow = (float) Math.pow(((iIntValue >> 16) & 255) / 255.0f, 2.2d);
        float fPow2 = (float) Math.pow(((iIntValue >> 8) & 255) / 255.0f, 2.2d);
        float fPow3 = (float) Math.pow((iIntValue & 255) / 255.0f, 2.2d);
        float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
        float f18 = f17 + (((((iIntValue2 >> 24) & 255) / 255.0f) - f17) * f16);
        float fPow5 = fPow2 + ((((float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d)) - fPow2) * f16);
        float fPow6 = fPow3 + (f16 * (((float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d)) - fPow3));
        return Integer.valueOf((Math.round(((float) Math.pow(fPow + ((fPow4 - fPow) * f16), 0.45454545454545453d)) * 255.0f) << 16) | (Math.round(f18 * 255.0f) << 24) | (Math.round(((float) Math.pow(fPow5, 0.45454545454545453d)) * 255.0f) << 8) | Math.round(((float) Math.pow(fPow6, 0.45454545454545453d)) * 255.0f));
    }
}
