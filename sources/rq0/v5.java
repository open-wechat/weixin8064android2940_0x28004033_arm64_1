package rq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class v5 {

    /* renamed from: d, reason: collision with root package name */
    public static final v5 f348418d;

    /* renamed from: e, reason: collision with root package name */
    public static final v5 f348419e;

    /* renamed from: f, reason: collision with root package name */
    public static final v5 f348420f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ v5[] f348421g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f348422h;

    static {
        v5 v5Var = new v5("Unknown", 0);
        f348418d = v5Var;
        v5 v5Var2 = new v5("ShootComposing", 1);
        f348419e = v5Var2;
        v5 v5Var3 = new v5("Standalone", 2);
        f348420f = v5Var3;
        v5[] v5VarArr = {v5Var, v5Var2, v5Var3};
        f348421g = v5VarArr;
        f348422h = wh5.b.a(v5VarArr);
    }

    public v5(String str, int i16) {
    }

    public static v5 valueOf(String str) {
        return (v5) Enum.valueOf(v5.class, str);
    }

    public static v5[] values() {
        return (v5[]) f348421g.clone();
    }
}
