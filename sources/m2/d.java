package m2;

import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f302007a;

    /* renamed from: b, reason: collision with root package name */
    public final Float[] f302008b;

    public d(int i16) {
        this.f302007a = i16;
        Float[] fArr = new Float[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            fArr[i17] = Float.valueOf(0.0f);
        }
        this.f302008b = fArr;
    }

    public final float a(d a16) {
        o.g(a16, "a");
        float fFloatValue = 0.0f;
        for (int i16 = 0; i16 < this.f302007a; i16++) {
            fFloatValue += this.f302008b[i16].floatValue() * a16.f302008b[i16].floatValue();
        }
        return fFloatValue;
    }
}
