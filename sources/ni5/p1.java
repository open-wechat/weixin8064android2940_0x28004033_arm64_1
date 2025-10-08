package ni5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class p1 {

    /* renamed from: d, reason: collision with root package name */
    public static final p1 f311738d;

    /* renamed from: e, reason: collision with root package name */
    public static final p1 f311739e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p1[] f311740f;

    static {
        p1 p1Var = new p1("DECLARED", 0);
        f311738d = p1Var;
        p1 p1Var2 = new p1("INHERITED", 1);
        f311739e = p1Var2;
        p1[] p1VarArr = {p1Var, p1Var2};
        f311740f = p1VarArr;
        wh5.b.a(p1VarArr);
    }

    public p1(String str, int i16) {
    }

    public static p1 valueOf(String str) {
        return (p1) Enum.valueOf(p1.class, str);
    }

    public static p1[] values() {
        return (p1[]) f311740f.clone();
    }
}
