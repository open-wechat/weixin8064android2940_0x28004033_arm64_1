package cb1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class s1 {

    /* renamed from: d, reason: collision with root package name */
    public static final s1 f21666d;

    /* renamed from: e, reason: collision with root package name */
    public static final s1 f21667e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ s1[] f21668f;

    static {
        s1 s1Var = new s1("NORMAL", 0);
        f21666d = s1Var;
        s1 s1Var2 = new s1("WITH_ROUND_CIRCLE", 1);
        f21667e = s1Var2;
        s1[] s1VarArr = {s1Var, s1Var2};
        f21668f = s1VarArr;
        wh5.b.a(s1VarArr);
    }

    public s1(String str, int i16) {
    }

    public static s1 valueOf(String str) {
        return (s1) Enum.valueOf(s1.class, str);
    }

    public static s1[] values() {
        return (s1[]) f21668f.clone();
    }
}
