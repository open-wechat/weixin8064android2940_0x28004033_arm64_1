package ig3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static final g f269937e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f269938f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f269939g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f269940h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f269941i;

    /* renamed from: m, reason: collision with root package name */
    public static final g f269942m;

    /* renamed from: n, reason: collision with root package name */
    public static final g f269943n;

    /* renamed from: o, reason: collision with root package name */
    public static final g f269944o;

    /* renamed from: p, reason: collision with root package name */
    public static final g f269945p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ g[] f269946q;

    /* renamed from: d, reason: collision with root package name */
    public final int f269947d;

    static {
        g gVar = new g("Unknown", 0, 0);
        f269937e = gVar;
        g gVar2 = new g("Text", 1, 1);
        f269938f = gVar2;
        g gVar3 = new g("SingleVideo", 2, 2);
        f269939g = gVar3;
        g gVar4 = new g("SinglePic", 3, 3);
        f269940h = gVar4;
        g gVar5 = new g("Compound", 4, 4);
        f269941i = gVar5;
        g gVar6 = new g("FinderLive", 5, 5);
        f269942m = gVar6;
        g gVar7 = new g("SinglePicArticle", 6, 6);
        f269943n = gVar7;
        g gVar8 = new g("ThreePic", 7, 7);
        f269944o = gVar8;
        g gVar9 = new g("Loading", 8, 90);
        f269945p = gVar9;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, new g("FeatureCollapse", 9, 91)};
        f269946q = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16, int i17) {
        this.f269947d = i17;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f269946q.clone();
    }
}
