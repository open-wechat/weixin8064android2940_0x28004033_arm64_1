package wt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c0 {

    /* renamed from: e, reason: collision with root package name */
    public static final c0 f416954e;

    /* renamed from: f, reason: collision with root package name */
    public static final c0 f416955f;

    /* renamed from: g, reason: collision with root package name */
    public static final c0 f416956g;

    /* renamed from: h, reason: collision with root package name */
    public static final c0 f416957h;

    /* renamed from: i, reason: collision with root package name */
    public static final c0 f416958i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ c0[] f416959m;

    /* renamed from: d, reason: collision with root package name */
    public final int f416960d;

    static {
        c0 c0Var = new c0("WEBVIEW_MP", 0, 0);
        f416954e = c0Var;
        c0 c0Var2 = new c0("WEBVIEW", 1, 1);
        f416955f = c0Var2;
        c0 c0Var3 = new c0("APPBRAND", 2, 2);
        f416956g = c0Var3;
        c0 c0Var4 = new c0("IMAGE", 3, 3);
        f416957h = c0Var4;
        c0 c0Var5 = new c0("FINDER", 4, 4);
        f416958i = c0Var5;
        c0[] c0VarArr = {c0Var, c0Var2, c0Var3, c0Var4, c0Var5};
        f416959m = c0VarArr;
        wh5.b.a(c0VarArr);
    }

    public c0(String str, int i16, int i17) {
        this.f416960d = i17;
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f416959m.clone();
    }
}
