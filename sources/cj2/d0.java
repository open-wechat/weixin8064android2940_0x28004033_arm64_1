package cj2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d0 {

    /* renamed from: f, reason: collision with root package name */
    public static final d0 f24046f;

    /* renamed from: g, reason: collision with root package name */
    public static final d0 f24047g;

    /* renamed from: h, reason: collision with root package name */
    public static final d0 f24048h;

    /* renamed from: i, reason: collision with root package name */
    public static final d0 f24049i;

    /* renamed from: m, reason: collision with root package name */
    public static final d0 f24050m;

    /* renamed from: n, reason: collision with root package name */
    public static final d0 f24051n;

    /* renamed from: o, reason: collision with root package name */
    public static final d0 f24052o;

    /* renamed from: p, reason: collision with root package name */
    public static final d0 f24053p;

    /* renamed from: q, reason: collision with root package name */
    public static final d0 f24054q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ d0[] f24055r;

    /* renamed from: d, reason: collision with root package name */
    public final int f24056d;

    /* renamed from: e, reason: collision with root package name */
    public int f24057e = 0;

    static {
        d0 d0Var = new d0("OutSideRedDot", 0, 1);
        f24046f = d0Var;
        d0 d0Var2 = new d0("InsideRedDot", 1, 2);
        f24047g = d0Var2;
        d0 d0Var3 = new d0("OutSideTimeout", 2, 3);
        f24048h = d0Var3;
        d0 d0Var4 = new d0("InsideConfigNotify", 3, 4);
        f24049i = d0Var4;
        d0 d0Var5 = new d0("OutSideJumpHot", 4, 5);
        f24050m = d0Var5;
        d0 d0Var6 = new d0("EnterLoad", 5, 6);
        f24051n = d0Var6;
        d0 d0Var7 = new d0("InsideTimeout", 6, 7);
        f24052o = d0Var7;
        d0 d0Var8 = new d0("RefreshContinue", 7, 8);
        f24053p = d0Var8;
        d0 d0Var9 = new d0("WxForeground", 8, 10);
        f24054q = d0Var9;
        d0[] d0VarArr = {d0Var, d0Var2, d0Var3, d0Var4, d0Var5, d0Var6, d0Var7, d0Var8, d0Var9};
        f24055r = d0VarArr;
        wh5.b.a(d0VarArr);
    }

    public d0(String str, int i16, int i17) {
        this.f24056d = i17;
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) f24055r.clone();
    }
}
