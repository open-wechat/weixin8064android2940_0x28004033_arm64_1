package rq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class m9 {

    /* renamed from: d, reason: collision with root package name */
    public static final m9 f348147d;

    /* renamed from: e, reason: collision with root package name */
    public static final m9 f348148e;

    /* renamed from: f, reason: collision with root package name */
    public static final m9 f348149f;

    /* renamed from: g, reason: collision with root package name */
    public static final m9 f348150g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ m9[] f348151h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f348152i;

    static {
        m9 m9Var = new m9("OCR", 0);
        f348147d = m9Var;
        m9 m9Var2 = new m9("RETRIEVER", 1);
        f348148e = m9Var2;
        m9 m9Var3 = new m9("LOCAL_ASR", 2);
        f348149f = m9Var3;
        m9 m9Var4 = new m9("REMOTE_ASR", 3);
        f348150g = m9Var4;
        m9[] m9VarArr = {m9Var, m9Var2, m9Var3, m9Var4};
        f348151h = m9VarArr;
        f348152i = wh5.b.a(m9VarArr);
    }

    public m9(String str, int i16) {
    }

    public static m9 valueOf(String str) {
        return (m9) Enum.valueOf(m9.class, str);
    }

    public static m9[] values() {
        return (m9[]) f348151h.clone();
    }
}
