package ox1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static final g f323015e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f323016f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f323017g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f323018h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f323019i;

    /* renamed from: m, reason: collision with root package name */
    public static final g f323020m;

    /* renamed from: n, reason: collision with root package name */
    public static final g f323021n;

    /* renamed from: o, reason: collision with root package name */
    public static final g f323022o;

    /* renamed from: p, reason: collision with root package name */
    public static final g f323023p;

    /* renamed from: q, reason: collision with root package name */
    public static final g f323024q;

    /* renamed from: r, reason: collision with root package name */
    public static final g f323025r;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ g[] f323026s;

    /* renamed from: d, reason: collision with root package name */
    public final int f323027d;

    static {
        g gVar = new g("INVALIDATE", 0, -1);
        g gVar2 = new g("TOUCH", 1, 0);
        f323015e = gVar2;
        g gVar3 = new g("SINGLE_CLICK", 2, 1);
        f323016f = gVar3;
        g gVar4 = new g("LONG_CLICK", 3, 2);
        f323017g = gVar4;
        g gVar5 = new g("DOUBLE_CLICK", 4, 3);
        f323018h = gVar5;
        g gVar6 = new g("ITEM_CLICK", 5, 4);
        f323019i = gVar6;
        g gVar7 = new g("ITEM_LONG_CLICK", 6, 5);
        f323020m = gVar7;
        g gVar8 = new g("ITEM_SELECTED", 7, 6);
        f323021n = gVar8;
        g gVar9 = new g("DRAG", 8, 7);
        f323022o = gVar9;
        g gVar10 = new g("KEY", 9, 8);
        f323023p = gVar10;
        g gVar11 = new g("HOVER", 10, 9);
        f323024q = gVar11;
        g gVar12 = new g("GLIDE", 11, 10);
        f323025r = gVar12;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, gVar10, gVar11, gVar12};
        f323026s = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16, int i17) {
        this.f323027d = i17;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f323026s.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return name() + '=' + this.f323027d;
    }
}
