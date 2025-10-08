package tq4;

/* loaded from: classes11.dex */
public abstract class of {

    /* renamed from: a, reason: collision with root package name */
    public static int f366641a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f366642b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f366643c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f366644d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f366645e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f366646f;

    static {
        int iIntValue = Integer.decode(com.tencent.mm.sdk.platformtools.z.f182622g).intValue();
        f366641a = iIntValue;
        int i16 = iIntValue & 255;
        f366642b = i16 >= 48 && i16 <= 95;
        int i17 = iIntValue & 255;
        f366643c = i17 >= 64 && i17 <= 79;
        f366644d = (iIntValue & 255) >= 96;
        f366645e = com.tencent.mm.sdk.platformtools.y8.a(iIntValue);
        f366646f = com.tencent.mm.sdk.platformtools.y8.b(f366641a);
        nh5.a.d(null, com.tencent.mm.sdk.platformtools.z.f182622g);
    }
}
