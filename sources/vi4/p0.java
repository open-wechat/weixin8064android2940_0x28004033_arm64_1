package vi4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class p0 {

    /* renamed from: e, reason: collision with root package name */
    public static final p0 f382887e;

    /* renamed from: f, reason: collision with root package name */
    public static final p0 f382888f;

    /* renamed from: g, reason: collision with root package name */
    public static final p0 f382889g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p0[] f382890h;

    /* renamed from: d, reason: collision with root package name */
    public final int f382891d;

    static {
        p0 p0Var = new p0("None", 0, 0);
        f382887e = p0Var;
        p0 p0Var2 = new p0("DoTrans", 1, 1);
        f382888f = p0Var2;
        p0 p0Var3 = new p0("DoRevert", 2, 2);
        f382889g = p0Var3;
        p0[] p0VarArr = {p0Var, p0Var2, p0Var3};
        f382890h = p0VarArr;
        wh5.b.a(p0VarArr);
    }

    public p0(String str, int i16, int i17) {
        this.f382891d = i17;
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) f382890h.clone();
    }
}
