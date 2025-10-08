package ki5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class a0 {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f290478d;

    /* renamed from: e, reason: collision with root package name */
    public static final a0 f290479e;

    /* renamed from: f, reason: collision with root package name */
    public static final a0 f290480f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a0[] f290481g;

    static {
        a0 a0Var = new a0("INVARIANT", 0);
        f290478d = a0Var;
        a0 a0Var2 = new a0("IN", 1);
        f290479e = a0Var2;
        a0 a0Var3 = new a0("OUT", 2);
        f290480f = a0Var3;
        a0[] a0VarArr = {a0Var, a0Var2, a0Var3};
        f290481g = a0VarArr;
        wh5.b.a(a0VarArr);
    }

    public a0(String str, int i16) {
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f290481g.clone();
    }
}
