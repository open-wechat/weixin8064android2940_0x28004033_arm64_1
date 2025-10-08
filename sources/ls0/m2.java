package ls0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class m2 {

    /* renamed from: d, reason: collision with root package name */
    public static final m2 f299813d;

    /* renamed from: e, reason: collision with root package name */
    public static final m2 f299814e;

    /* renamed from: f, reason: collision with root package name */
    public static final m2 f299815f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ m2[] f299816g;

    static {
        m2 m2Var = new m2("OutputStatusInit", 0);
        f299813d = m2Var;
        m2 m2Var2 = new m2("OutputStatusScreen", 1);
        f299814e = m2Var2;
        m2 m2Var3 = new m2("OutputStatusToTexture", 2);
        f299815f = m2Var3;
        m2[] m2VarArr = {m2Var, m2Var2, m2Var3};
        f299816g = m2VarArr;
        wh5.b.a(m2VarArr);
    }

    public m2(String str, int i16) {
    }

    public static m2 valueOf(String str) {
        return (m2) Enum.valueOf(m2.class, str);
    }

    public static m2[] values() {
        return (m2[]) f299816g.clone();
    }
}
