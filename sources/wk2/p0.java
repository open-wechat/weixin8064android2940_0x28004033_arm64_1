package wk2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class p0 {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f393032d;

    /* renamed from: e, reason: collision with root package name */
    public static final p0 f393033e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p0[] f393034f;

    static {
        p0 p0Var = new p0("Coupon", 0);
        f393032d = p0Var;
        p0 p0Var2 = new p0("Goods", 1);
        f393033e = p0Var2;
        p0[] p0VarArr = {p0Var, p0Var2, new p0("Detail", 2)};
        f393034f = p0VarArr;
        wh5.b.a(p0VarArr);
    }

    public p0(String str, int i16) {
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) f393034f.clone();
    }
}
