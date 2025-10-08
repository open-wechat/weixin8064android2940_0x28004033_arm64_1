package hr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class h0 {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f264450d;

    /* renamed from: e, reason: collision with root package name */
    public static final h0 f264451e;

    /* renamed from: f, reason: collision with root package name */
    public static final h0 f264452f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ h0[] f264453g;

    static {
        h0 h0Var = new h0("ZERO", 0);
        f264450d = h0Var;
        h0 h0Var2 = new h0("THREE", 1);
        f264451e = h0Var2;
        h0 h0Var3 = new h0("TEN", 2);
        f264452f = h0Var3;
        h0[] h0VarArr = {h0Var, h0Var2, h0Var3};
        f264453g = h0VarArr;
        wh5.b.a(h0VarArr);
    }

    public h0(String str, int i16) {
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) f264453g.clone();
    }
}
