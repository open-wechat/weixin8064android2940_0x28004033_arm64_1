package rq2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class g0 {

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f348570d;

    /* renamed from: e, reason: collision with root package name */
    public static final g0 f348571e;

    /* renamed from: f, reason: collision with root package name */
    public static final g0 f348572f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g0[] f348573g;

    static {
        g0 g0Var = new g0("Delay", 0);
        f348570d = g0Var;
        g0 g0Var2 = new g0("Background", 1);
        f348571e = g0Var2;
        g0 g0Var3 = new g0("Memory", 2);
        g0 g0Var4 = new g0("Force", 3);
        f348572f = g0Var4;
        g0[] g0VarArr = {g0Var, g0Var2, g0Var3, g0Var4};
        f348573g = g0VarArr;
        wh5.b.a(g0VarArr);
    }

    public g0(String str, int i16) {
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) f348573g.clone();
    }
}
