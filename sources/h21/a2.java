package h21;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a2 {

    /* renamed from: d, reason: collision with root package name */
    public static final a2 f258100d;

    /* renamed from: e, reason: collision with root package name */
    public static final a2 f258101e;

    /* renamed from: f, reason: collision with root package name */
    public static final a2 f258102f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a2[] f258103g;

    static {
        a2 a2Var = new a2("NORMAL", 0);
        f258100d = a2Var;
        a2 a2Var2 = new a2("SINGLE_CLOSE", 1);
        f258101e = a2Var2;
        a2 a2Var3 = new a2("HIDE", 2);
        f258102f = a2Var3;
        a2[] a2VarArr = {a2Var, a2Var2, a2Var3};
        f258103g = a2VarArr;
        wh5.b.a(a2VarArr);
    }

    public a2(String str, int i16) {
    }

    public static a2 valueOf(String str) {
        return (a2) Enum.valueOf(a2.class, str);
    }

    public static a2[] values() {
        return (a2[]) f258103g.clone();
    }
}
