package kh4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class g0 {

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f289515d;

    /* renamed from: e, reason: collision with root package name */
    public static final g0 f289516e;

    /* renamed from: f, reason: collision with root package name */
    public static final g0 f289517f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g0[] f289518g;

    static {
        g0 g0Var = new g0("Main", 0);
        f289515d = g0Var;
        g0 g0Var2 = new g0("Engine", 1);
        f289516e = g0Var2;
        g0 g0Var3 = new g0("Client", 2);
        f289517f = g0Var3;
        g0[] g0VarArr = {g0Var, g0Var2, g0Var3};
        f289518g = g0VarArr;
        wh5.b.a(g0VarArr);
    }

    public g0(String str, int i16) {
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) f289518g.clone();
    }
}
