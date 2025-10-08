package js0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class i0 {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f283535d;

    /* renamed from: e, reason: collision with root package name */
    public static final i0 f283536e;

    /* renamed from: f, reason: collision with root package name */
    public static final i0 f283537f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ i0[] f283538g;

    static {
        i0 i0Var = new i0("Unloaded", 0);
        f283535d = i0Var;
        i0 i0Var2 = new i0("Loading", 1);
        f283536e = i0Var2;
        i0 i0Var3 = new i0("Loaded", 2);
        f283537f = i0Var3;
        i0[] i0VarArr = {i0Var, i0Var2, i0Var3};
        f283538g = i0VarArr;
        wh5.b.a(i0VarArr);
    }

    public i0(String str, int i16) {
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) f283538g.clone();
    }
}
