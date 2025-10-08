package ii0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final d f270148e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f270149f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f270150g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f270151h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f270152i;

    /* renamed from: m, reason: collision with root package name */
    public static final e f270153m;

    /* renamed from: n, reason: collision with root package name */
    public static final e f270154n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ e[] f270155o;

    /* renamed from: d, reason: collision with root package name */
    public final int f270156d;

    static {
        e eVar = new e("Unknown", 0, 0);
        f270149f = eVar;
        e eVar2 = new e("Excellent", 1, 1);
        f270150g = eVar2;
        e eVar3 = new e("Good", 2, 2);
        f270151h = eVar3;
        e eVar4 = new e("Poor", 3, 3);
        f270152i = eVar4;
        e eVar5 = new e("Bad", 4, 4);
        f270153m = eVar5;
        e eVar6 = new e("Vbad", 5, 5);
        e eVar7 = new e("Down", 6, 6);
        f270154n = eVar7;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7};
        f270155o = eVarArr;
        wh5.b.a(eVarArr);
        f270148e = new d(null);
    }

    public e(String str, int i16, int i17) {
        this.f270156d = i17;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f270155o.clone();
    }
}
