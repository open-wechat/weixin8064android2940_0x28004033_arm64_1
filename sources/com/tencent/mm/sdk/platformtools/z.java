package com.tencent.mm.sdk.platformtools;

/* loaded from: classes11.dex */
public abstract class z {

    /* renamed from: a */
    public static String f182616a;

    /* renamed from: b */
    public static String f182617b;

    /* renamed from: c */
    public static String f182618c;

    /* renamed from: d */
    public static String f182619d;

    /* renamed from: e */
    public static String f182620e;

    /* renamed from: f */
    public static String f182621f;

    /* renamed from: h */
    public static int f182623h;

    /* renamed from: i */
    public static boolean f182624i;

    /* renamed from: j */
    public static String f182625j;

    /* renamed from: k */
    public static boolean f182626k;

    /* renamed from: l */
    public static String f182627l;

    /* renamed from: m */
    public static String f182628m;

    /* renamed from: n */
    public static String f182629n;

    /* renamed from: o */
    public static String f182630o;

    /* renamed from: p */
    public static String f182631p;

    /* renamed from: q */
    public static String f182632q;

    /* renamed from: r */
    public static int f182633r;

    /* renamed from: s */
    public static int f182634s;

    /* renamed from: t */
    public static boolean f182635t;

    /* renamed from: u */
    public static final z1 f182636u = new z1();

    /* renamed from: g */
    public static String f182622g;

    /* renamed from: v */
    public static final String f182637v = f182622g;

    public static String a() {
        String str;
        StringBuilder sb6 = new StringBuilder();
        String str2 = f182616a;
        String str3 = f182618c;
        String str4 = f182620e;
        sb6.append(String.format("[b.ver] %s\n", y.a(f182637v, vj0.a.f383343c)));
        sb6.append(String.format("[tag  ] %s\n", y.a(str2, vj0.a.f383346f)));
        sb6.append(String.format("[time ] %s\n", y.a(str3, vj0.a.f383345e)));
        sb6.append(String.format("[cmd  ] %s\n", y.a(f182619d, vj0.a.f383347g)));
        sb6.append(String.format("[rev  ] %s\n", y.a(str4, vj0.a.f383342b)));
        Object[] objArr = new Object[1];
        if (!(!"false".equalsIgnoreCase(vj0.a.f383341a))) {
            str = "disabled";
        } else if (vj0.a.f383348h == null) {
            str = vj0.a.f383342b;
        } else {
            str = vj0.a.f383342b + "." + vj0.a.f383348h;
        }
        objArr[0] = str;
        sb6.append(String.format("[p.rev] %s\n", objArr));
        Object[] objArr2 = new Object[1];
        objArr2[0] = f182626k ? "arm64-v8a" : "armeabi-v7a";
        sb6.append(String.format("[eabi ] %s\n", objArr2));
        sb6.append(String.format("[feature_id] %s\n", f182636u.a("FEATURE_ID")));
        return sb6.toString();
    }
}
