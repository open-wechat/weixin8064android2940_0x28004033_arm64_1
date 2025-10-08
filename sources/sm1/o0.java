package sm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class o0 {

    /* renamed from: e, reason: collision with root package name */
    public static final o0 f357404e;

    /* renamed from: f, reason: collision with root package name */
    public static final o0 f357405f;

    /* renamed from: g, reason: collision with root package name */
    public static final o0 f357406g;

    /* renamed from: h, reason: collision with root package name */
    public static final o0 f357407h;

    /* renamed from: i, reason: collision with root package name */
    public static final o0 f357408i;

    /* renamed from: m, reason: collision with root package name */
    public static final o0 f357409m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ o0[] f357410n;

    /* renamed from: d, reason: collision with root package name */
    public String f357411d;

    static {
        o0 o0Var = new o0("IDLE", 0, "");
        f357404e = o0Var;
        o0 o0Var2 = new o0("LOADING", 1, "");
        f357405f = o0Var2;
        o0 o0Var3 = new o0("DELETING", 2, "");
        f357406g = o0Var3;
        o0 o0Var4 = new o0("INCOMPLETE", 3, "");
        f357407h = o0Var4;
        o0 o0Var5 = new o0("UP_TO_DATE", 4, "");
        f357408i = o0Var5;
        o0 o0Var6 = new o0("FAILED", 5, "");
        f357409m = o0Var6;
        o0[] o0VarArr = {o0Var, o0Var2, o0Var3, o0Var4, o0Var5, o0Var6};
        f357410n = o0VarArr;
        wh5.b.a(o0VarArr);
    }

    public o0(String str, int i16, String str2) {
        this.f357411d = str2;
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f357410n.clone();
    }
}
