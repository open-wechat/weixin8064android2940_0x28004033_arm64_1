package np0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class y2 {

    /* renamed from: e, reason: collision with root package name */
    public static final x2 f313266e;

    /* renamed from: f, reason: collision with root package name */
    public static final y2 f313267f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y2[] f313268g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f313269h;

    /* renamed from: d, reason: collision with root package name */
    public final int f313270d;

    static {
        y2 y2Var = new y2("TIMBRE", 0, 1);
        f313267f = y2Var;
        y2[] y2VarArr = {y2Var, new y2("DIVIDER", 1, 0)};
        f313268g = y2VarArr;
        f313269h = wh5.b.a(y2VarArr);
        f313266e = new x2(null);
    }

    public y2(String str, int i16, int i17) {
        this.f313270d = i17;
    }

    public static y2 valueOf(String str) {
        return (y2) Enum.valueOf(y2.class, str);
    }

    public static y2[] values() {
        return (y2[]) f313268g.clone();
    }
}
