package jm2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class w1 {

    /* renamed from: d, reason: collision with root package name */
    public static final w1 f281224d;

    /* renamed from: e, reason: collision with root package name */
    public static final w1 f281225e;

    /* renamed from: f, reason: collision with root package name */
    public static final w1 f281226f;

    /* renamed from: g, reason: collision with root package name */
    public static final w1 f281227g;

    /* renamed from: h, reason: collision with root package name */
    public static final w1 f281228h;

    /* renamed from: i, reason: collision with root package name */
    public static final w1 f281229i;

    /* renamed from: m, reason: collision with root package name */
    public static final w1 f281230m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ w1[] f281231n;

    static {
        w1 w1Var = new w1("LIKE_COMMENT", 0);
        f281224d = w1Var;
        w1 w1Var2 = new w1("UNLIKE_COMMENT", 1);
        f281225e = w1Var2;
        w1 w1Var3 = new w1("DISLIKE_COMMENT", 2);
        f281226f = w1Var3;
        w1 w1Var4 = new w1("RECOMMEND_COMMENT", 3);
        f281227g = w1Var4;
        w1 w1Var5 = new w1("UNRECOMMEND_COMMENT", 4);
        f281228h = w1Var5;
        w1 w1Var6 = new w1("LIKE_BULLET", 5);
        f281229i = w1Var6;
        w1 w1Var7 = new w1("UNLIKE_BULLET", 6);
        f281230m = w1Var7;
        w1[] w1VarArr = {w1Var, w1Var2, w1Var3, w1Var4, w1Var5, w1Var6, w1Var7};
        f281231n = w1VarArr;
        wh5.b.a(w1VarArr);
    }

    public w1(String str, int i16) {
    }

    public static w1 valueOf(String str) {
        return (w1) Enum.valueOf(w1.class, str);
    }

    public static w1[] values() {
        return (w1[]) f281231n.clone();
    }
}
