package go3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class p1 {

    /* renamed from: d, reason: collision with root package name */
    public static final p1 f255010d;

    /* renamed from: e, reason: collision with root package name */
    public static final p1 f255011e;

    /* renamed from: f, reason: collision with root package name */
    public static final p1 f255012f;

    /* renamed from: g, reason: collision with root package name */
    public static final p1 f255013g;

    /* renamed from: h, reason: collision with root package name */
    public static final p1 f255014h;

    /* renamed from: i, reason: collision with root package name */
    public static final p1 f255015i;

    /* renamed from: m, reason: collision with root package name */
    public static final p1 f255016m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ p1[] f255017n;

    static {
        p1 p1Var = new p1("MODEL_PATH_INVALID", 0);
        f255010d = p1Var;
        p1 p1Var2 = new p1("COPY_AND_CHECK_MD5_SUCC", 1);
        f255011e = p1Var2;
        p1 p1Var3 = new p1("FILE_EXIST_CHECK_MD5_SUC", 2);
        f255012f = p1Var3;
        p1 p1Var4 = new p1("COPY_SUCC_BUT_CHECK_MD5_FAIL", 3);
        f255013g = p1Var4;
        p1 p1Var5 = new p1("RE_COPY_AND_CHECK_MD5_SUCC", 4);
        f255014h = p1Var5;
        p1 p1Var6 = new p1("RE_COPY_SUCC_BUT_MD5_FAIL", 5);
        f255015i = p1Var6;
        p1 p1Var7 = new p1("CHECK_EXCEPTION", 6);
        f255016m = p1Var7;
        p1[] p1VarArr = {p1Var, p1Var2, p1Var3, p1Var4, p1Var5, p1Var6, p1Var7};
        f255017n = p1VarArr;
        wh5.b.a(p1VarArr);
    }

    public p1(String str, int i16) {
    }

    public static p1 valueOf(String str) {
        return (p1) Enum.valueOf(p1.class, str);
    }

    public static p1[] values() {
        return (p1[]) f255017n.clone();
    }
}
