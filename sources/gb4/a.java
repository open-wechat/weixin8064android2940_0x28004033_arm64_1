package gb4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f237156e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f237157f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f237158g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f237159h;

    /* renamed from: d, reason: collision with root package name */
    public final int f237160d;

    static {
        a aVar = new a("None", 0, 0);
        f237156e = aVar;
        a aVar2 = new a("Auto", 1, 1);
        f237157f = aVar2;
        a aVar3 = new a("Manual", 2, 2);
        f237158g = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f237159h = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
        this.f237160d = i17;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f237159h.clone();
    }
}
