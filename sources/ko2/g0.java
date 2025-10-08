package ko2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class g0 {

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f292626d;

    /* renamed from: e, reason: collision with root package name */
    public static final g0 f292627e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ g0[] f292628f;

    static {
        g0 g0Var = new g0("NORMAL", 0);
        f292626d = g0Var;
        g0 g0Var2 = new g0("IN_PREVIEW_UI", 1);
        f292627e = g0Var2;
        g0[] g0VarArr = {g0Var, g0Var2};
        f292628f = g0VarArr;
        wh5.b.a(g0VarArr);
    }

    public g0(String str, int i16) {
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) f292628f.clone();
    }
}
