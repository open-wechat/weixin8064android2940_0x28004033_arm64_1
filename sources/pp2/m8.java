package pp2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class m8 {

    /* renamed from: d, reason: collision with root package name */
    public static final m8 f329513d;

    /* renamed from: e, reason: collision with root package name */
    public static final m8 f329514e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ m8[] f329515f;

    static {
        m8 m8Var = new m8("FINDER_POI_REDIRECT_TYPE_DEFAULT", 0);
        f329513d = m8Var;
        m8 m8Var2 = new m8("FINDER_POI_REDIRECT_TYPE_POI_PAGE", 1);
        m8 m8Var3 = new m8("FINDER_POI_REDIRECT_TYPE_MPH5", 2);
        m8 m8Var4 = new m8("FINDER_POI_REDIRECT_TYPE_USER_PAGE", 3);
        m8 m8Var5 = new m8("FINDER_POI_REDIRECT_TYPE_MAP", 4);
        f329514e = m8Var5;
        m8[] m8VarArr = {m8Var, m8Var2, m8Var3, m8Var4, m8Var5};
        f329515f = m8VarArr;
        wh5.b.a(m8VarArr);
    }

    public m8(String str, int i16) {
    }

    public static m8 valueOf(String str) {
        return (m8) Enum.valueOf(m8.class, str);
    }

    public static m8[] values() {
        return (m8[]) f329515f.clone();
    }
}
