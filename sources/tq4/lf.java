package tq4;

/* loaded from: classes11.dex */
public abstract class lf extends mf {

    /* renamed from: a */
    public static int f366620a = 2;

    /* renamed from: f */
    public static long f366625f;

    /* renamed from: b */
    public static final String f366621b = vn.q.f384893b;

    /* renamed from: c */
    public static final String f366622c = vn.q.f384894c;

    /* renamed from: d */
    public static final String f366623d = vn.q.f384895d;

    /* renamed from: e */
    public static final String f366624e = vn.q.f384898g;

    /* renamed from: g */
    public static int f366626g = of.f366641a;

    /* renamed from: h */
    public static boolean f366627h = of.f366642b;

    /* renamed from: i */
    public static boolean f366628i = of.f366643c;

    /* renamed from: j */
    public static boolean f366629j = of.f366644d;

    /* renamed from: k */
    public static boolean f366630k = of.f366645e;

    /* renamed from: l */
    public static boolean f366631l = of.f366646f;

    public static String a() {
        return vn.q.f384896e;
    }

    public static void b(int i16) {
        of.f366641a = i16;
        of.f366645e = com.tencent.mm.sdk.platformtools.y8.a(i16);
        int i17 = of.f366641a & 255;
        of.f366642b = i17 >= 48 && i17 <= 95;
        of.f366644d = (of.f366641a & 255) >= 96;
        of.f366646f = com.tencent.mm.sdk.platformtools.y8.b(of.f366641a);
        int i18 = of.f366641a & 255;
        of.f366643c = i18 >= 64 && i18 <= 79;
        f366626g = of.f366641a;
        f366630k = of.f366645e;
        f366627h = of.f366642b;
        f366629j = of.f366644d;
        f366631l = of.f366646f;
        f366628i = of.f366643c;
    }
}
