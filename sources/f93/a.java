package f93;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f227515e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f227516f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f227517g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f227518h;

    /* renamed from: d, reason: collision with root package name */
    public final int f227519d;

    static {
        a aVar = new a("UNKNOWN", 0, 0);
        a aVar2 = new a("FLOAT", 1, 1);
        f227515e = aVar2;
        a aVar3 = new a("STAR", 2, 2);
        f227516f = aVar3;
        a aVar4 = new a("NONE", 3, 9);
        f227517g = aVar4;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
        f227518h = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
        this.f227519d = i17;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f227518h.clone();
    }
}
