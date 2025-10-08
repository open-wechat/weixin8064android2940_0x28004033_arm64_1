package f73;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class l1 {

    /* renamed from: d, reason: collision with root package name */
    public static final l1 f226448d;

    /* renamed from: e, reason: collision with root package name */
    public static final l1 f226449e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l1[] f226450f;

    static {
        l1 l1Var = new l1("IDLE", 0);
        l1 l1Var2 = new l1("ONE", 1);
        f226448d = l1Var2;
        l1 l1Var3 = new l1("TWO", 2);
        f226449e = l1Var3;
        l1[] l1VarArr = {l1Var, l1Var2, l1Var3, new l1("PRERENDER", 3)};
        f226450f = l1VarArr;
        wh5.b.a(l1VarArr);
    }

    public l1(String str, int i16) {
    }

    public static l1 valueOf(String str) {
        return (l1) Enum.valueOf(l1.class, str);
    }

    public static l1[] values() {
        return (l1[]) f226450f.clone();
    }
}
