package eo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class m0 {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f222320d;

    /* renamed from: e, reason: collision with root package name */
    public static final m0 f222321e;

    /* renamed from: f, reason: collision with root package name */
    public static final m0 f222322f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ m0[] f222323g;

    static {
        m0 m0Var = new m0("STATUS_OK", 0);
        f222320d = m0Var;
        m0 m0Var2 = new m0("STATUS_LOW", 1);
        f222321e = m0Var2;
        m0 m0Var3 = new m0("STATUS_LOWER", 2);
        m0 m0Var4 = new m0("STATUS_LOWEST", 3);
        f222322f = m0Var4;
        m0[] m0VarArr = {m0Var, m0Var2, m0Var3, m0Var4};
        f222323g = m0VarArr;
        wh5.b.a(m0VarArr);
    }

    public m0(String str, int i16) {
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) f222323g.clone();
    }
}
