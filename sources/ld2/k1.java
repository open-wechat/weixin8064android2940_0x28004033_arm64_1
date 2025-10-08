package ld2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class k1 {

    /* renamed from: e, reason: collision with root package name */
    public static final k1 f297691e;

    /* renamed from: f, reason: collision with root package name */
    public static final k1 f297692f;

    /* renamed from: g, reason: collision with root package name */
    public static final k1 f297693g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k1[] f297694h;

    /* renamed from: d, reason: collision with root package name */
    public final int f297695d;

    static {
        k1 k1Var = new k1("SCORE_SDK", 0, 1);
        f297691e = k1Var;
        k1 k1Var2 = new k1("REVERB_SDK", 1, 2);
        f297692f = k1Var2;
        k1 k1Var3 = new k1("RESOURCE_SDK", 2, 3);
        f297693g = k1Var3;
        k1[] k1VarArr = {k1Var, k1Var2, k1Var3};
        f297694h = k1VarArr;
        wh5.b.a(k1VarArr);
    }

    public k1(String str, int i16, int i17) {
        this.f297695d = i17;
    }

    public static k1 valueOf(String str) {
        return (k1) Enum.valueOf(k1.class, str);
    }

    public static k1[] values() {
        return (k1[]) f297694h.clone();
    }
}
