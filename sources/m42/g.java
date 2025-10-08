package m42;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static final f f302266e;

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f302267f;

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f302268g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f302269h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f302270i;

    /* renamed from: m, reason: collision with root package name */
    public static final g f302271m;

    /* renamed from: n, reason: collision with root package name */
    public static final g f302272n;

    /* renamed from: o, reason: collision with root package name */
    public static final g f302273o;

    /* renamed from: p, reason: collision with root package name */
    public static final g f302274p;

    /* renamed from: q, reason: collision with root package name */
    public static final g f302275q;

    /* renamed from: r, reason: collision with root package name */
    public static final g f302276r;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ g[] f302277s;

    /* renamed from: d, reason: collision with root package name */
    public final int f302278d;

    static {
        g gVar = new g("NONE", 0, 0);
        f302269h = gVar;
        g gVar2 = new g("SNS", 1, 1);
        f302270i = gVar2;
        g gVar3 = new g("FINDER", 2, 2);
        f302271m = gVar3;
        g gVar4 = new g("LIVE", 3, 3);
        f302272n = gVar4;
        g gVar5 = new g("TING", 4, 4);
        f302273o = gVar5;
        g gVar6 = new g("BROWSE", 5, 5);
        f302274p = gVar6;
        g gVar7 = new g("SEARCH", 6, 6);
        f302275q = gVar7;
        g gVar8 = new g("GAME_CENTER", 7, 7);
        f302276r = gVar8;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, new g("NEARBY", 8, 8)};
        f302277s = gVarArr;
        wh5.b.a(gVarArr);
        f302266e = new f(null);
        f302267f = oh5.h.a(d.f302253d);
        f302268g = oh5.h.a(e.f302260d);
    }

    public g(String str, int i16, int i17) {
        this.f302278d = i17;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f302277s.clone();
    }
}
