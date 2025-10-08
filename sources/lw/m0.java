package lw;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class m0 {

    /* renamed from: e, reason: collision with root package name */
    public static final m0 f301147e;

    /* renamed from: f, reason: collision with root package name */
    public static final m0 f301148f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ m0[] f301149g;

    /* renamed from: d, reason: collision with root package name */
    public final long f301150d;

    static {
        m0 m0Var = new m0("BEFORE_SEND", 0, 1L);
        f301147e = m0Var;
        m0 m0Var2 = new m0("AFTER_SEND", 1, 2L);
        f301148f = m0Var2;
        m0[] m0VarArr = {m0Var, m0Var2};
        f301149g = m0VarArr;
        wh5.b.a(m0VarArr);
    }

    public m0(String str, int i16, long j16) {
        this.f301150d = j16;
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) f301149g.clone();
    }
}
