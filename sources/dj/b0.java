package dj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class b0 {

    /* renamed from: g, reason: collision with root package name */
    public static final b0 f211800g;

    /* renamed from: h, reason: collision with root package name */
    public static final b0 f211801h;

    /* renamed from: i, reason: collision with root package name */
    public static final b0 f211802i;

    /* renamed from: m, reason: collision with root package name */
    public static final b0 f211803m;

    /* renamed from: n, reason: collision with root package name */
    public static final b0 f211804n;

    /* renamed from: o, reason: collision with root package name */
    public static final b0 f211805o;

    /* renamed from: p, reason: collision with root package name */
    public static final b0 f211806p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ b0[] f211807q;

    /* renamed from: d, reason: collision with root package name */
    public final String f211808d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f211809e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f211810f;

    static {
        b0 b0Var = new b0("UNKNOWN", 0, "", false, false);
        f211800g = b0Var;
        boolean z16 = false;
        boolean z17 = false;
        kotlin.jvm.internal.i iVar = null;
        b0 b0Var2 = new b0("SEARCH_SIDEBAR", 1, "3129000639557638", z16, z17, 4, iVar);
        f211801h = b0Var2;
        boolean z18 = false;
        boolean z19 = false;
        b0 b0Var3 = new b0("PAY_DONE_BOTTOM", 2, "9149505629256890", false, false);
        f211802i = b0Var3;
        int i16 = 6;
        b0 b0Var4 = new b0("MESSAGE_SHARE", 3, "6149404629250842", z16, z17, i16, iVar);
        f211803m = b0Var4;
        int i17 = 6;
        kotlin.jvm.internal.i iVar2 = null;
        b0 b0Var5 = new b0("MESSAGE_FORWARD", 4, "1129709619951853", z18, z19, i17, iVar2);
        f211804n = b0Var5;
        b0 b0Var6 = new b0("BRAND_ARTICLE_SHARE", 5, "6149005689753884", z16, z17, i16, iVar);
        f211805o = b0Var6;
        b0 b0Var7 = new b0("FILES_SHARE", 6, "8199405689756825", z18, z19, i17, iVar2);
        f211806p = b0Var7;
        b0[] b0VarArr = {b0Var, b0Var2, b0Var3, b0Var4, b0Var5, b0Var6, b0Var7};
        f211807q = b0VarArr;
        wh5.b.a(b0VarArr);
    }

    public b0(String str, int i16, String str2, boolean z16, boolean z17) {
        this.f211808d = str2;
        this.f211809e = z16;
        this.f211810f = z17;
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) f211807q.clone();
    }

    public /* synthetic */ b0(String str, int i16, String str2, boolean z16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        this(str, i16, str2, (i17 & 2) != 0 ? true : z16, (i17 & 4) != 0 ? true : z17);
    }
}
