package od2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class f9 {

    /* renamed from: e, reason: collision with root package name */
    public static final f9 f318156e;

    /* renamed from: f, reason: collision with root package name */
    public static final f9 f318157f;

    /* renamed from: g, reason: collision with root package name */
    public static final f9 f318158g;

    /* renamed from: h, reason: collision with root package name */
    public static final f9 f318159h;

    /* renamed from: i, reason: collision with root package name */
    public static final f9 f318160i;

    /* renamed from: m, reason: collision with root package name */
    public static final f9 f318161m;

    /* renamed from: n, reason: collision with root package name */
    public static final f9 f318162n;

    /* renamed from: o, reason: collision with root package name */
    public static final f9 f318163o;

    /* renamed from: p, reason: collision with root package name */
    public static final f9 f318164p;

    /* renamed from: q, reason: collision with root package name */
    public static final f9 f318165q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ f9[] f318166r;

    /* renamed from: d, reason: collision with root package name */
    public final int f318167d;

    static {
        f9 f9Var = new f9("TUNE", 0, 1, "\u8c03\u97f3");
        f318156e = f9Var;
        f9 f9Var2 = new f9("STOP_PLAY", 1, 2, "\u7ed3\u675f");
        f318157f = f9Var2;
        f9 f9Var3 = new f9("REQUEST_SONG", 2, 3, "\u70b9\u6b4c");
        f318158g = f9Var3;
        f9 f9Var4 = new f9("PIN", 3, 4, "\u7f6e\u9876");
        f318159h = f9Var4;
        f9 f9Var5 = new f9("DELETE", 4, 5, "\u5220\u9664");
        f318160i = f9Var5;
        f9 f9Var6 = new f9("MORE", 5, 6, "\u66f4\u591a");
        f318161m = f9Var6;
        f9 f9Var7 = new f9("CONFIRM_STOP_PLAY", 6, 7, "\u786e\u8ba4\u7ed3\u675f\u534a\u5c4f");
        f318162n = f9Var7;
        f9 f9Var8 = new f9("PAUSE", 7, 8, "\u6682\u505c");
        f318163o = f9Var8;
        f9 f9Var9 = new f9("RESUME", 8, 9, "\u6062\u590d");
        f318164p = f9Var9;
        f9 f9Var10 = new f9("GO_REQUEST_SONG", 9, 10, "\u53bb\u70b9\u6b4c");
        f318165q = f9Var10;
        f9[] f9VarArr = {f9Var, f9Var2, f9Var3, f9Var4, f9Var5, f9Var6, f9Var7, f9Var8, f9Var9, f9Var10};
        f318166r = f9VarArr;
        wh5.b.a(f9VarArr);
    }

    public f9(String str, int i16, int i17, String str2) {
        this.f318167d = i17;
    }

    public static f9 valueOf(String str) {
        return (f9) Enum.valueOf(f9.class, str);
    }

    public static f9[] values() {
        return (f9[]) f318166r.clone();
    }
}
