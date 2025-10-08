package wa2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class n0 {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f390170d;

    /* renamed from: e, reason: collision with root package name */
    public static final n0 f390171e;

    /* renamed from: f, reason: collision with root package name */
    public static final n0 f390172f;

    /* renamed from: g, reason: collision with root package name */
    public static final n0 f390173g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ n0[] f390174h;

    static {
        n0 n0Var = new n0("LIVE_ROOM", 0);
        f390170d = n0Var;
        n0 n0Var2 = new n0("FLOAT_WINDOW", 1);
        f390171e = n0Var2;
        n0 n0Var3 = new n0("FEED_PREVIEW", 2);
        f390172f = n0Var3;
        n0 n0Var4 = new n0("LIVE_PREPARE", 3);
        f390173g = n0Var4;
        n0[] n0VarArr = {n0Var, n0Var2, n0Var3, n0Var4};
        f390174h = n0VarArr;
        wh5.b.a(n0VarArr);
    }

    public n0(String str, int i16) {
    }

    public static n0 valueOf(String str) {
        return (n0) Enum.valueOf(n0.class, str);
    }

    public static n0[] values() {
        return (n0[]) f390174h.clone();
    }
}
