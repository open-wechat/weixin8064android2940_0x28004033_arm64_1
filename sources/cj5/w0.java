package cj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class w0 {

    /* renamed from: e, reason: collision with root package name */
    public static final w0 f24369e;

    /* renamed from: f, reason: collision with root package name */
    public static final w0 f24370f;

    /* renamed from: g, reason: collision with root package name */
    public static final w0 f24371g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ w0[] f24372h;

    /* renamed from: d, reason: collision with root package name */
    public final String f24373d;

    static {
        w0 w0Var = new w0("IGNORE", 0, "ignore");
        f24369e = w0Var;
        w0 w0Var2 = new w0("WARN", 1, "warn");
        f24370f = w0Var2;
        w0 w0Var3 = new w0("STRICT", 2, "strict");
        f24371g = w0Var3;
        w0[] w0VarArr = {w0Var, w0Var2, w0Var3};
        f24372h = w0VarArr;
        wh5.b.a(w0VarArr);
    }

    public w0(String str, int i16, String str2) {
        this.f24373d = str2;
    }

    public static w0 valueOf(String str) {
        return (w0) Enum.valueOf(w0.class, str);
    }

    public static w0[] values() {
        return (w0[]) f24372h.clone();
    }
}
