package eo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class p0 {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f222337d;

    /* renamed from: e, reason: collision with root package name */
    public static final p0 f222338e;

    /* renamed from: f, reason: collision with root package name */
    public static final p0 f222339f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ p0[] f222340g;

    static {
        p0 p0Var = new p0("STATUS_OK", 0);
        f222337d = p0Var;
        p0 p0Var2 = new p0("STATUS_LOW", 1);
        f222338e = p0Var2;
        p0 p0Var3 = new p0("STATUS_DISABLE", 2);
        f222339f = p0Var3;
        p0[] p0VarArr = {p0Var, p0Var2, p0Var3};
        f222340g = p0VarArr;
        wh5.b.a(p0VarArr);
    }

    public p0(String str, int i16) {
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) f222340g.clone();
    }
}
