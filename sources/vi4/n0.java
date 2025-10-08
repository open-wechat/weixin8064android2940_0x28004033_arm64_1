package vi4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class n0 {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f382877d;

    /* renamed from: e, reason: collision with root package name */
    public static final n0 f382878e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ n0[] f382879f;

    static {
        n0 n0Var = new n0("None", 0, 0);
        n0 n0Var2 = new n0("Expose", 1, 1);
        f382877d = n0Var2;
        n0 n0Var3 = new n0("Click", 2, 2);
        f382878e = n0Var3;
        n0[] n0VarArr = {n0Var, n0Var2, n0Var3};
        f382879f = n0VarArr;
        wh5.b.a(n0VarArr);
    }

    public n0(String str, int i16, int i17) {
    }

    public static n0 valueOf(String str) {
        return (n0) Enum.valueOf(n0.class, str);
    }

    public static n0[] values() {
        return (n0[]) f382879f.clone();
    }
}
