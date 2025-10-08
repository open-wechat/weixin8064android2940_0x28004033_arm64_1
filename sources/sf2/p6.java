package sf2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class p6 {

    /* renamed from: d, reason: collision with root package name */
    public static final p6 f355522d;

    /* renamed from: e, reason: collision with root package name */
    public static final p6 f355523e;

    /* renamed from: f, reason: collision with root package name */
    public static final p6 f355524f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ p6[] f355525g;

    static {
        p6 p6Var = new p6("HEADER", 0);
        f355522d = p6Var;
        p6 p6Var2 = new p6("DESC", 1);
        f355523e = p6Var2;
        p6 p6Var3 = new p6("SHORT_TITLE", 2);
        f355524f = p6Var3;
        p6[] p6VarArr = {p6Var, p6Var2, p6Var3};
        f355525g = p6VarArr;
        wh5.b.a(p6VarArr);
    }

    public p6(String str, int i16) {
    }

    public static p6 valueOf(String str) {
        return (p6) Enum.valueOf(p6.class, str);
    }

    public static p6[] values() {
        return (p6[]) f355525g.clone();
    }
}
