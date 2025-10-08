package i1;

/* loaded from: classes12.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final float f266156a = 10;

    public static final float a(i3.f getRippleEndRadius, boolean z16, long j16) {
        kotlin.jvm.internal.o.g(getRippleEndRadius, "$this$getRippleEndRadius");
        float fB = z1.e.b(z1.f.a(z1.k.d(j16), z1.k.b(j16))) / 2.0f;
        return z16 ? fB + getRippleEndRadius.Q(f266156a) : fB;
    }
}
