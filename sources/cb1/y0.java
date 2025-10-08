package cb1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class y0 {

    /* renamed from: e, reason: collision with root package name */
    public static final y0 f21711e;

    /* renamed from: f, reason: collision with root package name */
    public static final y0 f21712f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y0[] f21713g;

    /* renamed from: d, reason: collision with root package name */
    public final int f21714d;

    static {
        y0 y0Var = new y0("START", 0, 1);
        f21711e = y0Var;
        y0 y0Var2 = new y0("STOP", 1, 2);
        f21712f = y0Var2;
        y0[] y0VarArr = {y0Var, y0Var2, new y0("CLICK", 2, 3)};
        f21713g = y0VarArr;
        wh5.b.a(y0VarArr);
    }

    public y0(String str, int i16, int i17) {
        this.f21714d = i17;
    }

    public static y0 valueOf(String str) {
        return (y0) Enum.valueOf(y0.class, str);
    }

    public static y0[] values() {
        return (y0[]) f21713g.clone();
    }
}
