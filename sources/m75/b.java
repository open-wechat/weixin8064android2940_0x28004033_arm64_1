package m75;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class b {

    /* renamed from: m, reason: collision with root package name */
    public static final b f303034m;

    /* renamed from: n, reason: collision with root package name */
    public static final b f303035n;

    /* renamed from: o, reason: collision with root package name */
    public static final b f303036o;

    /* renamed from: p, reason: collision with root package name */
    public static final b f303037p;

    /* renamed from: q, reason: collision with root package name */
    public static final b f303038q;

    /* renamed from: r, reason: collision with root package name */
    public static final b f303039r;

    /* renamed from: s, reason: collision with root package name */
    public static final b f303040s;

    /* renamed from: t, reason: collision with root package name */
    public static final b f303041t;

    /* renamed from: u, reason: collision with root package name */
    public static final b f303042u;

    /* renamed from: v, reason: collision with root package name */
    public static final b f303043v;

    /* renamed from: w, reason: collision with root package name */
    public static final b f303044w;

    /* renamed from: x, reason: collision with root package name */
    public static final b f303045x;

    /* renamed from: y, reason: collision with root package name */
    public static final b f303046y;

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ b[] f303047z;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f303048d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f303049e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f303050f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f303051g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f303052h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f303053i;

    static {
        b bVar = new b("LoadFinish", 0, 2, false, false, true, false);
        f303034m = bVar;
        b bVar2 = new b("LoadReleased", 1, 2, false, false, false, false);
        f303035n = bVar2;
        b bVar3 = new b("Loading", 2, 2, false, true, false, false);
        f303036o = bVar3;
        b bVar4 = new b("None", 3, 0, false, false, false, false);
        f303037p = bVar4;
        b bVar5 = new b("PullDownCanceled", 4, 1, false, false, false, false);
        f303038q = bVar5;
        b bVar6 = new b("PullDownToRefresh", 5, 1, true, false, false, false);
        f303039r = bVar6;
        b bVar7 = new b("PullUpCanceled", 6, 2, false, false, false, false);
        f303040s = bVar7;
        b bVar8 = new b("PullUpToLoad", 7, 2, true, false, false, false);
        f303041t = bVar8;
        b bVar9 = new b("RefreshFinish", 8, 1, false, false, true, false);
        f303042u = bVar9;
        b bVar10 = new b("RefreshReleased", 9, 1, false, false, false, false);
        f303043v = bVar10;
        b bVar11 = new b("Refreshing", 10, 1, false, true, false, false);
        f303044w = bVar11;
        b bVar12 = new b("ReleaseToLoad", 11, 2, true, false, false, true);
        f303045x = bVar12;
        b bVar13 = new b("ReleaseToRefresh", 12, 1, true, false, false, true);
        f303046y = bVar13;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13};
        f303047z = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17, boolean z16, boolean z17, boolean z18, boolean z19) {
        this.f303048d = i17 == 1;
        this.f303049e = i17 == 2;
        this.f303050f = z16;
        this.f303051g = z17;
        this.f303052h = z18;
        this.f303053i = z19;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f303047z.clone();
    }
}
