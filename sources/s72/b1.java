package s72;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class b1 {

    /* renamed from: e, reason: collision with root package name */
    public static final b1 f352797e;

    /* renamed from: f, reason: collision with root package name */
    public static final b1 f352798f;

    /* renamed from: g, reason: collision with root package name */
    public static final b1 f352799g;

    /* renamed from: h, reason: collision with root package name */
    public static final b1 f352800h;

    /* renamed from: i, reason: collision with root package name */
    public static final b1 f352801i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ b1[] f352802m;

    /* renamed from: d, reason: collision with root package name */
    public final int f352803d;

    static {
        b1 b1Var = new b1("HIDDEN_ROLE_ENTER_LIVE", 0, 0);
        f352797e = b1Var;
        b1 b1Var2 = new b1("NEW_USER_ENTER_LIVE", 1, 1);
        f352798f = b1Var2;
        b1 b1Var3 = new b1("LIKE", 2, 2);
        f352799g = b1Var3;
        b1 b1Var4 = new b1("SHARE_NEW_USER_GUIDE", 3, 3);
        f352800h = b1Var4;
        b1 b1Var5 = new b1("SHARE_LONG_CLICK_GUIDE", 4, 4);
        f352801i = b1Var5;
        b1[] b1VarArr = {b1Var, b1Var2, b1Var3, b1Var4, b1Var5};
        f352802m = b1VarArr;
        wh5.b.a(b1VarArr);
    }

    public b1(String str, int i16, int i17) {
        this.f352803d = i17;
    }

    public static b1 valueOf(String str) {
        return (b1) Enum.valueOf(b1.class, str);
    }

    public static b1[] values() {
        return (b1[]) f352802m.clone();
    }
}
