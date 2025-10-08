package cb1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class z0 {

    /* renamed from: e, reason: collision with root package name */
    public static final z0 f21722e;

    /* renamed from: f, reason: collision with root package name */
    public static final z0 f21723f;

    /* renamed from: g, reason: collision with root package name */
    public static final z0 f21724g;

    /* renamed from: h, reason: collision with root package name */
    public static final z0 f21725h;

    /* renamed from: i, reason: collision with root package name */
    public static final z0 f21726i;

    /* renamed from: m, reason: collision with root package name */
    public static final z0 f21727m;

    /* renamed from: n, reason: collision with root package name */
    public static final z0 f21728n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ z0[] f21729o;

    /* renamed from: d, reason: collision with root package name */
    public final int f21730d;

    static {
        z0 z0Var = new z0("NONE", 0, 0);
        f21722e = z0Var;
        z0 z0Var2 = new z0("TIPS", 1, 1);
        f21723f = z0Var2;
        z0 z0Var3 = new z0("LBS", 2, 2);
        f21724g = z0Var3;
        z0 z0Var4 = new z0("VOICE", 3, 4);
        f21725h = z0Var4;
        z0 z0Var5 = new z0("CAMERA", 4, 8);
        f21726i = z0Var5;
        z0 z0Var6 = new z0("KOU_BEI", 5, 16);
        f21727m = z0Var6;
        z0 z0Var7 = new z0("TRADE_SCORE", 6, 32);
        f21728n = z0Var7;
        z0[] z0VarArr = {z0Var, z0Var2, z0Var3, z0Var4, z0Var5, z0Var6, z0Var7, new z0("TRADE_COMMENT_DISH_INFO", 7, 64), new z0("TRADE_LOW_SCORE", 8, 128), new z0("GAME_REWARDS", 9, 256)};
        f21729o = z0VarArr;
        wh5.b.a(z0VarArr);
    }

    public z0(String str, int i16, int i17) {
        this.f21730d = i17;
    }

    public static z0 valueOf(String str) {
        return (z0) Enum.valueOf(z0.class, str);
    }

    public static z0[] values() {
        return (z0[]) f21729o.clone();
    }
}
