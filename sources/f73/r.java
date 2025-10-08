package f73;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class r {

    /* renamed from: e, reason: collision with root package name */
    public static final r f226525e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f226526f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f226527g;

    /* renamed from: h, reason: collision with root package name */
    public static final r f226528h;

    /* renamed from: i, reason: collision with root package name */
    public static final r f226529i;

    /* renamed from: m, reason: collision with root package name */
    public static final r f226530m;

    /* renamed from: n, reason: collision with root package name */
    public static final r f226531n;

    /* renamed from: o, reason: collision with root package name */
    public static final r f226532o;

    /* renamed from: p, reason: collision with root package name */
    public static final r f226533p;

    /* renamed from: q, reason: collision with root package name */
    public static final r f226534q;

    /* renamed from: r, reason: collision with root package name */
    public static final r f226535r;

    /* renamed from: s, reason: collision with root package name */
    public static final r f226536s;

    /* renamed from: t, reason: collision with root package name */
    public static final r f226537t;

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ r[] f226538u;

    /* renamed from: d, reason: collision with root package name */
    public final String f226539d;

    static {
        r rVar = new r("DOWNLOADER_IDLE", 0, "\u672a\u542f\u52a8");
        f226525e = rVar;
        r rVar2 = new r("DOWNLOADER_START", 1, "\u542f\u52a8\u4e0b\u8f7d");
        f226526f = rVar2;
        r rVar3 = new r("DOWNLOADER_RUNNING", 2, "\u4e0b\u8f7d\u4e2d");
        f226527g = rVar3;
        r rVar4 = new r("DOWNLOADER_COMPLETE", 3, "\u4e0b\u8f7d\u5b8c\u6210");
        f226528h = rVar4;
        r rVar5 = new r("DOWNLOADER_STOP", 4, "\u505c\u6b62\u4e0b\u8f7d");
        f226529i = rVar5;
        r rVar6 = new r("DOWNLOADER_LOCAL_CACHE", 5, "\u672c\u5730\u7f13\u5b58");
        f226530m = rVar6;
        r rVar7 = new r("PLAYER_IDLE", 6, "\u672a\u542f\u52a8");
        f226531n = rVar7;
        r rVar8 = new r("PLAYER_PRE_RENDER", 7, "\u9884\u6e32\u67d3");
        f226532o = rVar8;
        r rVar9 = new r("PLAYER_PRE_RENDER_COMPLETE", 8, "\u9884\u6e32\u67d3\u5b8c\u6210");
        f226533p = rVar9;
        r rVar10 = new r("PLAYER_START", 9, "\u542f\u52a8\u64ad\u653e");
        f226534q = rVar10;
        r rVar11 = new r("PLAYER_RUNNING", 10, "\u64ad\u653e\u4e2d");
        f226535r = rVar11;
        r rVar12 = new r("PLAYER_PAUSE", 11, "\u6682\u505c\u64ad\u653e");
        f226536s = rVar12;
        r rVar13 = new r("PLAYER_STOP", 12, "\u505c\u6b62\u64ad\u653e");
        f226537t = rVar13;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4, rVar5, rVar6, rVar7, rVar8, rVar9, rVar10, rVar11, rVar12, rVar13, new r("PLAYER_DESTROY", 13, "\u64ad\u653e\u5668\u88ab\u9500\u6bc1")};
        f226538u = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16, String str2) {
        this.f226539d = str2;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f226538u.clone();
    }
}
