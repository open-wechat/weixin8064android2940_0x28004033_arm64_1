package wt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b0 {

    /* renamed from: e, reason: collision with root package name */
    public static final b0 f416949e;

    /* renamed from: f, reason: collision with root package name */
    public static final b0 f416950f;

    /* renamed from: g, reason: collision with root package name */
    public static final b0 f416951g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b0[] f416952h;

    /* renamed from: d, reason: collision with root package name */
    public final int f416953d;

    static {
        b0 b0Var = new b0("WEBVIEW_MP", 0, 1);
        f416949e = b0Var;
        b0 b0Var2 = new b0("WEBVIEW_OTHER", 1, 2);
        f416950f = b0Var2;
        b0 b0Var3 = new b0("APPBRAND", 2, 3);
        f416951g = b0Var3;
        b0[] b0VarArr = {b0Var, b0Var2, b0Var3};
        f416952h = b0VarArr;
        wh5.b.a(b0VarArr);
    }

    public b0(String str, int i16, int i17) {
        this.f416953d = i17;
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) f416952h.clone();
    }
}
