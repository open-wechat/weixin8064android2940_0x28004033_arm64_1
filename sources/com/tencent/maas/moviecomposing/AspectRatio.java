package com.tencent.maas.moviecomposing;

/* loaded from: classes6.dex */
public class AspectRatio {

    /* renamed from: a, reason: collision with root package name */
    public final c f29811a;

    /* renamed from: b, reason: collision with root package name */
    public final double f29812b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29813c;

    /* renamed from: d, reason: collision with root package name */
    public final int f29814d;

    private AspectRatio(int i16, double d16, int i17, int i18) {
        c cVar;
        c[] cVarArrValues = c.values();
        int length = cVarArrValues.length;
        int i19 = 0;
        while (true) {
            if (i19 >= length) {
                cVar = c.ASPECT_RATIO_INVALID;
                break;
            }
            cVar = cVarArrValues[i19];
            if (cVar.f29925d == i16) {
                break;
            } else {
                i19++;
            }
        }
        this.f29811a = cVar;
        this.f29812b = d16;
        this.f29813c = i17;
        this.f29814d = i18;
    }

    public static AspectRatio a(c cVar) {
        return nativeFromTypeValue(cVar.f29925d);
    }

    private static native AspectRatio nativeFromSize(int i16, int i17);

    private static native AspectRatio nativeFromTypeValue(int i16);

    public int getAspectRatioTypeValue() {
        return this.f29811a.f29925d;
    }

    public int getHeight() {
        return this.f29814d;
    }

    public int getWidth() {
        return this.f29813c;
    }

    public String toString() {
        return "AspectRatio{aspectRatioType=" + this.f29811a + ", doubleValue=" + this.f29812b + ", width=" + this.f29813c + ", height=" + this.f29814d + '}';
    }
}
