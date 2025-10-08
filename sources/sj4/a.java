package sj4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f356803e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f356804f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f356805g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f356806h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f356807i;

    /* renamed from: m, reason: collision with root package name */
    public static final a f356808m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ a[] f356809n;

    /* renamed from: d, reason: collision with root package name */
    public final int f356810d;

    static {
        a aVar = new a("None", 0, 0);
        a aVar2 = new a("OnCreateUI", 1, 11);
        f356803e = aVar2;
        a aVar3 = new a("StartLoad", 2, 12);
        f356804f = aVar3;
        a aVar4 = new a("PageStart", 3, 13);
        f356805g = aVar4;
        a aVar5 = new a("PageCommit", 4, 14);
        f356806h = aVar5;
        a aVar6 = new a("PageFinish", 5, 15);
        f356807i = aVar6;
        a aVar7 = new a("OnConnect", 6, 21);
        f356808m = aVar7;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7};
        f356809n = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
        this.f356810d = i17;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f356809n.clone();
    }
}
