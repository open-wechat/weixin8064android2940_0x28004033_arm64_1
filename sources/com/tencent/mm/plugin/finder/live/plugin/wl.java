package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.FloatEvaluator;

/* loaded from: classes3.dex */
public final class wl extends FloatEvaluator {

    /* renamed from: a, reason: collision with root package name */
    public final di5.p f108898a;

    /* renamed from: b, reason: collision with root package name */
    public final float f108899b;

    public wl(int i16, int i17, di5.p pVar) {
        this.f108898a = pVar;
        this.f108899b = (i16 * 1.0f) / (i16 + i17);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.animation.TypeEvaluator
    public Float evaluate(float f16, Number number, Number number2) {
        float fFloatValue;
        float f17 = this.f108899b;
        di5.p pVar = this.f108898a;
        if (f16 < f17) {
            if (pVar != null) {
                pVar.invoke(Float.valueOf(f16), Boolean.TRUE);
            }
            if (number == null || number2 == null) {
                return Float.valueOf(0.0f);
            }
            fFloatValue = number.floatValue() + (((number2.floatValue() - number.floatValue()) * f16) / f17);
        } else {
            if (pVar != null) {
                pVar.invoke(Float.valueOf(f16), Boolean.FALSE);
            }
            Float f18 = number2 instanceof Float ? (Float) number2 : null;
            fFloatValue = f18 != null ? f18.floatValue() : 1.0f;
        }
        return Float.valueOf(fFloatValue);
    }
}
