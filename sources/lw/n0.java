package lw;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class n0 {

    /* renamed from: e, reason: collision with root package name */
    public static final n0 f301152e;

    /* renamed from: f, reason: collision with root package name */
    public static final n0 f301153f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ n0[] f301154g;

    /* renamed from: d, reason: collision with root package name */
    public final long f301155d;

    static {
        n0 n0Var = new n0("FULL_QUOTE", 0, 1L);
        f301152e = n0Var;
        n0 n0Var2 = new n0("PARTIAL_QUOTE", 1, 2L);
        f301153f = n0Var2;
        n0[] n0VarArr = {n0Var, n0Var2};
        f301154g = n0VarArr;
        wh5.b.a(n0VarArr);
    }

    public n0(String str, int i16, long j16) {
        this.f301155d = j16;
    }

    public static n0 valueOf(String str) {
        return (n0) Enum.valueOf(n0.class, str);
    }

    public static n0[] values() {
        return (n0[]) f301154g.clone();
    }
}
