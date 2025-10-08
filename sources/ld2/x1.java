package ld2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class x1 {

    /* renamed from: d, reason: collision with root package name */
    public static final x1 f297846d;

    /* renamed from: e, reason: collision with root package name */
    public static final x1 f297847e;

    /* renamed from: f, reason: collision with root package name */
    public static final x1 f297848f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ x1[] f297849g;

    static {
        x1 x1Var = new x1("TME", 0);
        f297846d = x1Var;
        x1 x1Var2 = new x1("Karaoke", 1);
        f297847e = x1Var2;
        x1 x1Var3 = new x1("TME_Karaoke", 2);
        f297848f = x1Var3;
        x1[] x1VarArr = {x1Var, x1Var2, x1Var3};
        f297849g = x1VarArr;
        wh5.b.a(x1VarArr);
    }

    public x1(String str, int i16) {
    }

    public static x1 valueOf(String str) {
        return (x1) Enum.valueOf(x1.class, str);
    }

    public static x1[] values() {
        return (x1[]) f297849g.clone();
    }
}
