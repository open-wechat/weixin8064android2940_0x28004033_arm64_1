package hr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class m0 {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f264469d;

    /* renamed from: e, reason: collision with root package name */
    public static final m0 f264470e;

    /* renamed from: f, reason: collision with root package name */
    public static final m0 f264471f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ m0[] f264472g;

    static {
        m0 m0Var = new m0("FLASH_AUTO", 0);
        f264469d = m0Var;
        m0 m0Var2 = new m0("FLASH_ON", 1);
        f264470e = m0Var2;
        m0 m0Var3 = new m0("FLASH_OFF", 2);
        f264471f = m0Var3;
        m0[] m0VarArr = {m0Var, m0Var2, m0Var3};
        f264472g = m0VarArr;
        wh5.b.a(m0VarArr);
    }

    public m0(String str, int i16) {
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) f264472g.clone();
    }
}
