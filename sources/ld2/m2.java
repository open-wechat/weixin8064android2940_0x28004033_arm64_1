package ld2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class m2 {

    /* renamed from: d, reason: collision with root package name */
    public static final m2 f297710d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ m2[] f297711e;

    static {
        m2 m2Var = new m2("RGBA", 0);
        f297710d = m2Var;
        m2[] m2VarArr = {m2Var, new m2("ARGB", 1)};
        f297711e = m2VarArr;
        wh5.b.a(m2VarArr);
    }

    public m2(String str, int i16) {
    }

    public static m2 valueOf(String str) {
        return (m2) Enum.valueOf(m2.class, str);
    }

    public static m2[] values() {
        return (m2[]) f297711e.clone();
    }
}
