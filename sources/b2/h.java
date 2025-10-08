package b2;

/* loaded from: classes12.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f11156a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f11157b;

    /* renamed from: c, reason: collision with root package name */
    public static final float[] f11158c;

    /* renamed from: d, reason: collision with root package name */
    public static final y f11159d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f11160e;

    /* renamed from: f, reason: collision with root package name */
    public static final y f11161f;

    /* renamed from: g, reason: collision with root package name */
    public static final y f11162g;

    /* renamed from: h, reason: collision with root package name */
    public static final y f11163h;

    /* renamed from: i, reason: collision with root package name */
    public static final y f11164i;

    /* renamed from: j, reason: collision with root package name */
    public static final y f11165j;

    /* renamed from: k, reason: collision with root package name */
    public static final y f11166k;

    /* renamed from: l, reason: collision with root package name */
    public static final y f11167l;

    /* renamed from: m, reason: collision with root package name */
    public static final y f11168m;

    /* renamed from: n, reason: collision with root package name */
    public static final y f11169n;

    /* renamed from: o, reason: collision with root package name */
    public static final y f11170o;

    /* renamed from: p, reason: collision with root package name */
    public static final y f11171p;

    /* renamed from: q, reason: collision with root package name */
    public static final y f11172q;

    /* renamed from: r, reason: collision with root package name */
    public static final d f11173r;

    /* renamed from: s, reason: collision with root package name */
    public static final d f11174s;

    /* renamed from: t, reason: collision with root package name */
    public static final y f11175t;

    /* renamed from: u, reason: collision with root package name */
    public static final d f11176u;

    /* renamed from: v, reason: collision with root package name */
    public static final d[] f11177v;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f11157b = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f11158c = fArr2;
        z zVar = new z(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d, 96, null);
        z zVar2 = new z(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d, 96, null);
        a0 a0Var = l.f11187d;
        y yVar = new y("sRGB IEC61966-2.1", fArr, a0Var, zVar, 0);
        f11159d = yVar;
        y yVar2 = new y("sRGB IEC61966-2.1 (Linear)", fArr, a0Var, 1.0d, 0.0f, 1.0f, 1);
        f11160e = yVar2;
        y yVar3 = new y("scRGB-nl IEC 61966-2-2:2003", fArr, a0Var, null, f.f11154d, g.f11155d, -0.799f, 2.399f, zVar, 2);
        f11161f = yVar3;
        y yVar4 = new y("scRGB IEC 61966-2-2:2003", fArr, a0Var, 1.0d, -0.5f, 7.499f, 3);
        f11162g = yVar4;
        y yVar5 = new y("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, a0Var, new z(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 4);
        f11163h = yVar5;
        y yVar6 = new y("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, a0Var, new z(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d, 0.0d, 0.0d, 96, null), 5);
        f11164i = yVar6;
        y yVar7 = new y("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new a0(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f11165j = yVar7;
        y yVar8 = new y("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, a0Var, zVar, 7);
        f11166k = yVar8;
        y yVar9 = new y("NTSC (1953)", fArr2, l.f11184a, new z(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 8);
        f11167l = yVar9;
        y yVar10 = new y("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, a0Var, new z(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 9);
        f11168m = yVar10;
        y yVar11 = new y("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, a0Var, 2.2d, 0.0f, 1.0f, 10);
        f11169n = yVar11;
        y yVar12 = new y("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, l.f11185b, new z(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d, 0.0d, 0.0d, 96, null), 11);
        f11170o = yVar12;
        a0 a0Var2 = l.f11186c;
        y yVar13 = new y("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, a0Var2, 1.0d, -65504.0f, 65504.0f, 12);
        f11171p = yVar13;
        y yVar14 = new y("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, a0Var2, 1.0d, -65504.0f, 65504.0f, 13);
        f11172q = yVar14;
        b0 b0Var = new b0("Generic XYZ", 14);
        f11173r = b0Var;
        m mVar = new m("Generic L*a*b*", 15);
        f11174s = mVar;
        y yVar15 = new y("None", fArr, a0Var, zVar2, 16);
        f11175t = yVar15;
        n nVar = new n("Oklab", 17);
        f11176u = nVar;
        f11177v = new d[]{yVar, yVar2, yVar3, yVar4, yVar5, yVar6, yVar7, yVar8, yVar9, yVar10, yVar11, yVar12, yVar13, yVar14, b0Var, mVar, yVar15, nVar};
    }
}
