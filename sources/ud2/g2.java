package ud2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class g2 {

    /* renamed from: e, reason: collision with root package name */
    public static final f2 f372230e;

    /* renamed from: f, reason: collision with root package name */
    public static final g2[] f372231f;

    /* renamed from: g, reason: collision with root package name */
    public static final g2 f372232g;

    /* renamed from: h, reason: collision with root package name */
    public static final g2 f372233h;

    /* renamed from: i, reason: collision with root package name */
    public static final g2 f372234i;

    /* renamed from: m, reason: collision with root package name */
    public static final g2 f372235m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ g2[] f372236n;

    /* renamed from: d, reason: collision with root package name */
    public final int f372237d;

    static {
        g2 g2Var = new g2("MODE_DARK", 0, 0);
        f372232g = g2Var;
        g2 g2Var2 = new g2("MODE_LIGHT", 1, 1);
        f372233h = g2Var2;
        g2 g2Var3 = new g2("MODE_AUTO", 2, 2);
        f372234i = g2Var3;
        g2 g2Var4 = new g2("MODE_LIGHT_BG", 3, 3);
        f372235m = g2Var4;
        g2[] g2VarArr = {g2Var, g2Var2, g2Var3, g2Var4};
        f372236n = g2VarArr;
        wh5.b.a(g2VarArr);
        f372230e = new f2(null);
        f372231f = values();
    }

    public g2(String str, int i16, int i17) {
        this.f372237d = i17;
    }

    public static g2 valueOf(String str) {
        return (g2) Enum.valueOf(g2.class, str);
    }

    public static g2[] values() {
        return (g2[]) f372236n.clone();
    }
}
