package ld2;

import android.graphics.LinearGradient;

/* loaded from: classes2.dex */
public final class n1 {

    /* renamed from: a, reason: collision with root package name */
    public final di5.p f297720a;

    public n1(int[] colors, float[] fArr) {
        kotlin.jvm.internal.o.g(colors, "colors");
        if (colors.length == 1) {
            int i16 = colors[0];
            colors = new int[]{i16, i16};
        }
        this.f297720a = new m1(colors, fArr);
    }

    public final LinearGradient a(int i16, int i17) {
        return (LinearGradient) this.f297720a.invoke(Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public n1(di5.p customGradientCreator) {
        kotlin.jvm.internal.o.g(customGradientCreator, "customGradientCreator");
        this.f297720a = customGradientCreator;
    }
}
