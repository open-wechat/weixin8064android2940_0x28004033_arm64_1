package r54;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class m1 {

    /* renamed from: d, reason: collision with root package name */
    public static final m1 f342563d;

    /* renamed from: e, reason: collision with root package name */
    public static final m1 f342564e;

    /* renamed from: f, reason: collision with root package name */
    public static final m1 f342565f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ m1[] f342566g;

    static {
        m1 m1Var = new m1("NONE", 0);
        f342563d = m1Var;
        m1 m1Var2 = new m1("OPENED", 1);
        f342564e = m1Var2;
        m1 m1Var3 = new m1("CLOSED", 2);
        f342565f = m1Var3;
        m1[] m1VarArr = {m1Var, m1Var2, m1Var3};
        f342566g = m1VarArr;
        wh5.b.a(m1VarArr);
    }

    public m1(String str, int i16) {
    }

    public static m1 valueOf(String str) {
        return (m1) Enum.valueOf(m1.class, str);
    }

    public static m1[] values() {
        return (m1[]) f342566g.clone();
    }
}
