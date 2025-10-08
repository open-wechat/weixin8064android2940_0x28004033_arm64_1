package rq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class p1 {

    /* renamed from: d, reason: collision with root package name */
    public static final p1 f348233d;

    /* renamed from: e, reason: collision with root package name */
    public static final p1 f348234e;

    /* renamed from: f, reason: collision with root package name */
    public static final p1 f348235f;

    /* renamed from: g, reason: collision with root package name */
    public static final p1 f348236g;

    /* renamed from: h, reason: collision with root package name */
    public static final p1 f348237h;

    /* renamed from: i, reason: collision with root package name */
    public static final p1 f348238i;

    /* renamed from: m, reason: collision with root package name */
    public static final p1 f348239m;

    /* renamed from: n, reason: collision with root package name */
    public static final p1 f348240n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ p1[] f348241o;

    static {
        p1 p1Var = new p1("UNINITIALIZED", 0);
        f348233d = p1Var;
        p1 p1Var2 = new p1("BUILDING_TIMELINE_AND_PREPARING_PLAYBACK_SESSION", 1);
        f348234e = p1Var2;
        p1 p1Var3 = new p1("TIMELINE_READY", 2);
        f348235f = p1Var3;
        p1 p1Var4 = new p1("PREPARING_PLAYBACK_SESSION", 3);
        f348236g = p1Var4;
        p1 p1Var5 = new p1("PLAYBACK", 4);
        f348237h = p1Var5;
        p1 p1Var6 = new p1("RELEASING_PLAYBACK_SESSION", 5);
        f348238i = p1Var6;
        p1 p1Var7 = new p1("EXPORTING", 6);
        f348239m = p1Var7;
        p1 p1Var8 = new p1("RELEASING", 7);
        p1 p1Var9 = new p1("ERROR", 8);
        f348240n = p1Var9;
        p1[] p1VarArr = {p1Var, p1Var2, p1Var3, p1Var4, p1Var5, p1Var6, p1Var7, p1Var8, p1Var9};
        f348241o = p1VarArr;
        wh5.b.a(p1VarArr);
    }

    public p1(String str, int i16) {
    }

    public static p1 valueOf(String str) {
        return (p1) Enum.valueOf(p1.class, str);
    }

    public static p1[] values() {
        return (p1[]) f348241o.clone();
    }
}
