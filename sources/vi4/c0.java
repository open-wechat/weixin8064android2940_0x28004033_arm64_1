package vi4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c0 {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f382824d;

    /* renamed from: e, reason: collision with root package name */
    public static final c0 f382825e;

    /* renamed from: f, reason: collision with root package name */
    public static final c0 f382826f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c0[] f382827g;

    static {
        c0 c0Var = new c0("None", 0);
        f382824d = c0Var;
        c0 c0Var2 = new c0("SwitchToOrgImmediate", 1);
        f382825e = c0Var2;
        c0 c0Var3 = new c0("SwitchToHelpImmediate", 2);
        f382826f = c0Var3;
        c0[] c0VarArr = {c0Var, c0Var2, c0Var3};
        f382827g = c0VarArr;
        wh5.b.a(c0VarArr);
    }

    public c0(String str, int i16) {
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f382827g.clone();
    }
}
