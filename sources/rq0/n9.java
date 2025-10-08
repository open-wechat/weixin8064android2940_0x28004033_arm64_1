package rq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class n9 {

    /* renamed from: d, reason: collision with root package name */
    public static final n9 f348189d;

    /* renamed from: e, reason: collision with root package name */
    public static final n9 f348190e;

    /* renamed from: f, reason: collision with root package name */
    public static final n9 f348191f;

    /* renamed from: g, reason: collision with root package name */
    public static final n9 f348192g;

    /* renamed from: h, reason: collision with root package name */
    public static final n9 f348193h;

    /* renamed from: i, reason: collision with root package name */
    public static final n9 f348194i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ n9[] f348195m;

    static {
        n9 n9Var = new n9("UNDEFINED", 0);
        f348189d = n9Var;
        n9 n9Var2 = new n9("APPEARING", 1);
        f348190e = n9Var2;
        n9 n9Var3 = new n9("APPEARED", 2);
        f348191f = n9Var3;
        n9 n9Var4 = new n9("DISAPPEARING", 3);
        f348192g = n9Var4;
        n9 n9Var5 = new n9("DISAPPEARED", 4);
        f348193h = n9Var5;
        n9 n9Var6 = new n9("CANCELED", 5);
        f348194i = n9Var6;
        n9[] n9VarArr = {n9Var, n9Var2, n9Var3, n9Var4, n9Var5, n9Var6};
        f348195m = n9VarArr;
        wh5.b.a(n9VarArr);
    }

    public n9(String str, int i16) {
    }

    public static n9 valueOf(String str) {
        return (n9) Enum.valueOf(n9.class, str);
    }

    public static n9[] values() {
        return (n9[]) f348195m.clone();
    }
}
