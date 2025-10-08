package m42;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class w1 {

    /* renamed from: e, reason: collision with root package name */
    public static final w1 f302417e;

    /* renamed from: f, reason: collision with root package name */
    public static final w1 f302418f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ w1[] f302419g;

    /* renamed from: d, reason: collision with root package name */
    public final int f302420d;

    static {
        w1 w1Var = new w1("CLICK", 0, 1);
        f302417e = w1Var;
        w1 w1Var2 = new w1("EXIST", 1, 2);
        f302418f = w1Var2;
        w1[] w1VarArr = {w1Var, w1Var2};
        f302419g = w1VarArr;
        wh5.b.a(w1VarArr);
    }

    public w1(String str, int i16, int i17) {
        this.f302420d = i17;
    }

    public static w1 valueOf(String str) {
        return (w1) Enum.valueOf(w1.class, str);
    }

    public static w1[] values() {
        return (w1[]) f302419g.clone();
    }
}
