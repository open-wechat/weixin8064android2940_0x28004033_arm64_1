package kj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class d1 {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f290723d;

    /* renamed from: e, reason: collision with root package name */
    public static final d1 f290724e;

    /* renamed from: f, reason: collision with root package name */
    public static final d1 f290725f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d1[] f290726g;

    static {
        d1 d1Var = new d1("FLEXIBLE_LOWER", 0);
        f290723d = d1Var;
        d1 d1Var2 = new d1("FLEXIBLE_UPPER", 1);
        f290724e = d1Var2;
        d1 d1Var3 = new d1("INFLEXIBLE", 2);
        f290725f = d1Var3;
        d1[] d1VarArr = {d1Var, d1Var2, d1Var3};
        f290726g = d1VarArr;
        wh5.b.a(d1VarArr);
    }

    public d1(String str, int i16) {
    }

    public static d1 valueOf(String str) {
        return (d1) Enum.valueOf(d1.class, str);
    }

    public static d1[] values() {
        return (d1[]) f290726g.clone();
    }
}
