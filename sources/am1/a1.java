package am1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a1 {

    /* renamed from: d, reason: collision with root package name */
    public static final a1 f4322d;

    /* renamed from: e, reason: collision with root package name */
    public static final a1 f4323e;

    /* renamed from: f, reason: collision with root package name */
    public static final a1 f4324f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a1[] f4325g;

    static {
        a1 a1Var = new a1("FETCH_DATA_NO_CACHE", 0);
        f4322d = a1Var;
        a1 a1Var2 = new a1("FETCH_DATA_WITH_CACHE", 1);
        f4323e = a1Var2;
        a1 a1Var3 = new a1("SYNC_DATA_MODIFICATION", 2);
        f4324f = a1Var3;
        a1[] a1VarArr = {a1Var, a1Var2, a1Var3};
        f4325g = a1VarArr;
        wh5.b.a(a1VarArr);
    }

    public a1(String str, int i16) {
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) f4325g.clone();
    }
}
