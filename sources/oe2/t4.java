package oe2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class t4 {

    /* renamed from: e, reason: collision with root package name */
    public static final t4 f319111e;

    /* renamed from: f, reason: collision with root package name */
    public static final t4 f319112f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ t4[] f319113g;

    /* renamed from: d, reason: collision with root package name */
    public final int f319114d;

    static {
        t4 t4Var = new t4("SMALL", 0, 30);
        f319111e = t4Var;
        t4 t4Var2 = new t4("BIG", 1, 100);
        f319112f = t4Var2;
        t4[] t4VarArr = {t4Var, t4Var2};
        f319113g = t4VarArr;
        wh5.b.a(t4VarArr);
    }

    public t4(String str, int i16, int i17) {
        this.f319114d = i17;
    }

    public static t4 valueOf(String str) {
        return (t4) Enum.valueOf(t4.class, str);
    }

    public static t4[] values() {
        return (t4[]) f319113g.clone();
    }
}
