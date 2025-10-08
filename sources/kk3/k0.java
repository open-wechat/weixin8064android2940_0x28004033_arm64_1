package kk3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class k0 {

    /* renamed from: e, reason: collision with root package name */
    public static final k0 f290944e;

    /* renamed from: f, reason: collision with root package name */
    public static final k0 f290945f;

    /* renamed from: g, reason: collision with root package name */
    public static final k0 f290946g;

    /* renamed from: h, reason: collision with root package name */
    public static final k0 f290947h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ k0[] f290948i;

    /* renamed from: d, reason: collision with root package name */
    public final int f290949d;

    static {
        k0 k0Var = new k0("Template", 0, 1);
        k0 k0Var2 = new k0("Music", 1, 2);
        f290944e = k0Var2;
        k0 k0Var3 = new k0("Filter", 2, 3);
        k0 k0Var4 = new k0("Effect", 3, 4);
        k0 k0Var5 = new k0("Text", 4, 5);
        k0 k0Var6 = new k0("Clip", 5, 6);
        f290945f = k0Var6;
        k0 k0Var7 = new k0("FancyText", 6, 7);
        f290946g = k0Var7;
        k0 k0Var8 = new k0("Sticker", 7, 8);
        f290947h = k0Var8;
        k0[] k0VarArr = {k0Var, k0Var2, k0Var3, k0Var4, k0Var5, k0Var6, k0Var7, k0Var8};
        f290948i = k0VarArr;
        wh5.b.a(k0VarArr);
    }

    public k0(String str, int i16, int i17) {
        this.f290949d = i17;
    }

    public static k0 valueOf(String str) {
        return (k0) Enum.valueOf(k0.class, str);
    }

    public static k0[] values() {
        return (k0[]) f290948i.clone();
    }
}
