package xy4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f428395e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f428396f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f428397g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f428398h;

    /* renamed from: i, reason: collision with root package name */
    public static final b f428399i;

    /* renamed from: m, reason: collision with root package name */
    public static final b f428400m;

    /* renamed from: n, reason: collision with root package name */
    public static final b f428401n;

    /* renamed from: o, reason: collision with root package name */
    public static final b f428402o;

    /* renamed from: p, reason: collision with root package name */
    public static final b f428403p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ b[] f428404q;

    /* renamed from: d, reason: collision with root package name */
    public final int f428405d;

    static {
        b bVar = new b("TEXT", 0, 0);
        f428395e = bVar;
        b bVar2 = new b("IMAGE", 1, 1);
        f428396f = bVar2;
        b bVar3 = new b("FILE", 2, 2);
        f428397g = bVar3;
        b bVar4 = new b("URL", 3, 3);
        f428398h = bVar4;
        b bVar5 = new b("MUSIC", 4, 4);
        f428399i = bVar5;
        b bVar6 = new b("PAY", 5, 5);
        f428400m = bVar6;
        b bVar7 = new b("APP_BRAND", 6, 6);
        f428401n = bVar7;
        b bVar8 = new b("SHOP_PRODUCT", 7, 7);
        f428402o = bVar8;
        b bVar9 = new b("GIFT", 8, 8);
        f428403p = bVar9;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9};
        f428404q = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
        this.f428405d = i17;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f428404q.clone();
    }
}
