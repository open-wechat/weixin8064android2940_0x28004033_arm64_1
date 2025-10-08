package lt4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    public static final l f300493e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f300494f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f300495g;

    /* renamed from: h, reason: collision with root package name */
    public static final l f300496h;

    /* renamed from: i, reason: collision with root package name */
    public static final l f300497i;

    /* renamed from: m, reason: collision with root package name */
    public static final l f300498m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ l[] f300499n;

    /* renamed from: d, reason: collision with root package name */
    public final String f300500d;

    static {
        l lVar = new l("Equal", 0, "=");
        f300493e = lVar;
        l lVar2 = new l("NotEqual", 1, "<>");
        f300494f = lVar2;
        l lVar3 = new l("LargerThan", 2, ">");
        f300495g = lVar3;
        l lVar4 = new l("SmallerThan", 3, "<");
        f300496h = lVar4;
        l lVar5 = new l("LargerEqual", 4, ">=");
        f300497i = lVar5;
        l lVar6 = new l("SmallerEqual", 5, "<=");
        f300498m = lVar6;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4, lVar5, lVar6};
        f300499n = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16, String str2) {
        this.f300500d = str2;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f300499n.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f300500d;
    }
}
