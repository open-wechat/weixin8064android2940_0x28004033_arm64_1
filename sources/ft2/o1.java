package ft2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class o1 {

    /* renamed from: d, reason: collision with root package name */
    public static final o1 f233469d;

    /* renamed from: e, reason: collision with root package name */
    public static final o1 f233470e;

    /* renamed from: f, reason: collision with root package name */
    public static final o1 f233471f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o1[] f233472g;

    static {
        o1 o1Var = new o1("IDLE", 0);
        f233469d = o1Var;
        o1 o1Var2 = new o1("UP", 1);
        f233470e = o1Var2;
        o1 o1Var3 = new o1("DOWN", 2);
        f233471f = o1Var3;
        o1[] o1VarArr = {o1Var, o1Var2, o1Var3};
        f233472g = o1VarArr;
        wh5.b.a(o1VarArr);
    }

    public o1(String str, int i16) {
    }

    public static o1 valueOf(String str) {
        return (o1) Enum.valueOf(o1.class, str);
    }

    public static o1[] values() {
        return (o1[]) f233472g.clone();
    }
}
