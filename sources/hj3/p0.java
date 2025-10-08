package hj3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class p0 {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f262222d;

    /* renamed from: e, reason: collision with root package name */
    public static final p0 f262223e;

    /* renamed from: f, reason: collision with root package name */
    public static final p0 f262224f;

    /* renamed from: g, reason: collision with root package name */
    public static final p0 f262225g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p0[] f262226h;

    static {
        p0 p0Var = new p0("POSITION_LEFT", 0, 0);
        f262222d = p0Var;
        p0 p0Var2 = new p0("POSITION_TOP", 1, 1);
        f262223e = p0Var2;
        p0 p0Var3 = new p0("POSITION_RIGHT", 2, 2);
        f262224f = p0Var3;
        p0 p0Var4 = new p0("POSITION_BOTTOM", 3, 3);
        f262225g = p0Var4;
        p0[] p0VarArr = {p0Var, p0Var2, p0Var3, p0Var4};
        f262226h = p0VarArr;
        wh5.b.a(p0VarArr);
    }

    public p0(String str, int i16, int i17) {
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) f262226h.clone();
    }
}
