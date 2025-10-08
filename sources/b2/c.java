package b2;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final long f11146a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f11147b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f11148c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f11149d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f11150e = 0;

    static {
        long j16 = 3;
        long j17 = j16 << 32;
        f11146a = (0 & KeyboardMap.kValueMask) | j17;
        f11147b = (1 & KeyboardMap.kValueMask) | j17;
        f11148c = j17 | (2 & KeyboardMap.kValueMask);
        f11149d = (j16 & KeyboardMap.kValueMask) | (4 << 32);
    }

    public static final boolean a(long j16, long j17) {
        return j16 == j17;
    }

    public static String b(long j16) {
        return a(j16, f11146a) ? "Rgb" : a(j16, f11147b) ? "Xyz" : a(j16, f11148c) ? "Lab" : a(j16, f11149d) ? "Cmyk" : "Unknown";
    }
}
