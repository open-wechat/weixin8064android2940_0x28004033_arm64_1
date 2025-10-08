package w61;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class r1 {

    /* renamed from: d, reason: collision with root package name */
    public static final r1 f389152d;

    /* renamed from: e, reason: collision with root package name */
    public static final r1 f389153e;

    /* renamed from: f, reason: collision with root package name */
    public static final r1 f389154f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ r1[] f389155g;

    static {
        r1 r1Var = new r1("Default", 0);
        f389152d = r1Var;
        r1 r1Var2 = new r1("Sensitive", 1);
        f389153e = r1Var2;
        r1 r1Var3 = new r1("SmStorage", 2);
        f389154f = r1Var3;
        r1[] r1VarArr = {r1Var, r1Var2, r1Var3};
        f389155g = r1VarArr;
        wh5.b.a(r1VarArr);
    }

    public r1(String str, int i16) {
    }

    public static r1 valueOf(String str) {
        return (r1) Enum.valueOf(r1.class, str);
    }

    public static r1[] values() {
        return (r1[]) f389155g.clone();
    }
}
