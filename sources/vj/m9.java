package vj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class m9 {

    /* renamed from: d, reason: collision with root package name */
    public static final m9 f383184d;

    /* renamed from: e, reason: collision with root package name */
    public static final m9 f383185e;

    /* renamed from: f, reason: collision with root package name */
    public static final m9 f383186f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ m9[] f383187g;

    static {
        m9 m9Var = new m9("SOURCE_GALLERY_UI", 0);
        f383184d = m9Var;
        m9 m9Var2 = new m9("SOURCE_SNS_PUBLISH_UI", 1);
        f383185e = m9Var2;
        m9 m9Var3 = new m9("SOURCE_SNS_MJ_TEMPLATE", 2);
        f383186f = m9Var3;
        m9[] m9VarArr = {m9Var, m9Var2, m9Var3};
        f383187g = m9VarArr;
        wh5.b.a(m9VarArr);
    }

    public m9(String str, int i16) {
    }

    public static m9 valueOf(String str) {
        return (m9) Enum.valueOf(m9.class, str);
    }

    public static m9[] values() {
        return (m9[]) f383187g.clone();
    }
}
