package to2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class n2 {

    /* renamed from: d, reason: collision with root package name */
    public static final n2 f366308d;

    /* renamed from: e, reason: collision with root package name */
    public static final n2 f366309e;

    /* renamed from: f, reason: collision with root package name */
    public static final n2 f366310f;

    /* renamed from: g, reason: collision with root package name */
    public static final n2 f366311g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ n2[] f366312h;

    static {
        n2 n2Var = new n2("Default", 0);
        f366308d = n2Var;
        n2 n2Var2 = new n2("HardRefresh", 1);
        f366309e = n2Var2;
        n2 n2Var3 = new n2("Timeout", 2);
        f366310f = n2Var3;
        n2 n2Var4 = new n2("InCacheTime", 3);
        f366311g = n2Var4;
        n2[] n2VarArr = {n2Var, n2Var2, n2Var3, n2Var4};
        f366312h = n2VarArr;
        wh5.b.a(n2VarArr);
    }

    public n2(String str, int i16) {
    }

    public static n2 valueOf(String str) {
        return (n2) Enum.valueOf(n2.class, str);
    }

    public static n2[] values() {
        return (n2[]) f366312h.clone();
    }
}
