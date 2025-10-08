package od2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class k7 {

    /* renamed from: d, reason: collision with root package name */
    public static final k7 f318334d;

    /* renamed from: e, reason: collision with root package name */
    public static final k7 f318335e;

    /* renamed from: f, reason: collision with root package name */
    public static final k7 f318336f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k7[] f318337g;

    static {
        k7 k7Var = new k7("HEADER", 0);
        f318334d = k7Var;
        k7 k7Var2 = new k7("ITEM", 1);
        f318335e = k7Var2;
        k7 k7Var3 = new k7("FOOTER", 2);
        f318336f = k7Var3;
        k7[] k7VarArr = {k7Var, k7Var2, k7Var3};
        f318337g = k7VarArr;
        wh5.b.a(k7VarArr);
    }

    public k7(String str, int i16) {
    }

    public static k7 valueOf(String str) {
        return (k7) Enum.valueOf(k7.class, str);
    }

    public static k7[] values() {
        return (k7[]) f318337g.clone();
    }
}
