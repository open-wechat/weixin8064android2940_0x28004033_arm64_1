package ls0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class x2 {

    /* renamed from: d, reason: collision with root package name */
    public static final x2 f300151d;

    /* renamed from: e, reason: collision with root package name */
    public static final x2 f300152e;

    /* renamed from: f, reason: collision with root package name */
    public static final x2 f300153f;

    /* renamed from: g, reason: collision with root package name */
    public static final x2 f300154g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ x2[] f300155h;

    static {
        x2 x2Var = new x2("UNINITIALIZED", 0);
        f300151d = x2Var;
        x2 x2Var2 = new x2("INITIALIZING", 1);
        f300152e = x2Var2;
        x2 x2Var3 = new x2("INITIALIZED", 2);
        f300153f = x2Var3;
        x2 x2Var4 = new x2("RELEASING", 3);
        f300154g = x2Var4;
        x2[] x2VarArr = {x2Var, x2Var2, x2Var3, x2Var4};
        f300155h = x2VarArr;
        wh5.b.a(x2VarArr);
    }

    public x2(String str, int i16) {
    }

    public static x2 valueOf(String str) {
        return (x2) Enum.valueOf(x2.class, str);
    }

    public static x2[] values() {
        return (x2[]) f300155h.clone();
    }
}
