package ut1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class f0 {

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f375584d;

    /* renamed from: e, reason: collision with root package name */
    public static final f0 f375585e;

    /* renamed from: f, reason: collision with root package name */
    public static final f0 f375586f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f0[] f375587g;

    static {
        f0 f0Var = new f0("None", 0);
        f375584d = f0Var;
        f0 f0Var2 = new f0("Start", 1);
        f375585e = f0Var2;
        f0 f0Var3 = new f0("End", 2);
        f375586f = f0Var3;
        f0[] f0VarArr = {f0Var, f0Var2, f0Var3};
        f375587g = f0VarArr;
        wh5.b.a(f0VarArr);
    }

    public f0(String str, int i16) {
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) f375587g.clone();
    }
}
