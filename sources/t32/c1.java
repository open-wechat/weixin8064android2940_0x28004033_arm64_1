package t32;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c1 {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f360403d;

    /* renamed from: e, reason: collision with root package name */
    public static final c1 f360404e;

    /* renamed from: f, reason: collision with root package name */
    public static final c1 f360405f;

    /* renamed from: g, reason: collision with root package name */
    public static final c1 f360406g;

    /* renamed from: h, reason: collision with root package name */
    public static final c1 f360407h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ c1[] f360408i;

    static {
        c1 c1Var = new c1("TAB", 0);
        f360403d = c1Var;
        c1 c1Var2 = new c1("FG", 1);
        f360404e = c1Var2;
        c1 c1Var3 = new c1("EXIT", 2);
        f360405f = c1Var3;
        c1 c1Var4 = new c1("NORMAL", 3);
        c1 c1Var5 = new c1("DEF", 4);
        f360406g = c1Var5;
        c1 c1Var6 = new c1("LAUNCH", 5);
        f360407h = c1Var6;
        c1[] c1VarArr = {c1Var, c1Var2, c1Var3, c1Var4, c1Var5, c1Var6};
        f360408i = c1VarArr;
        wh5.b.a(c1VarArr);
    }

    public c1(String str, int i16) {
    }

    public static c1 valueOf(String str) {
        return (c1) Enum.valueOf(c1.class, str);
    }

    public static c1[] values() {
        return (c1[]) f360408i.clone();
    }
}
