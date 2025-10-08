package to2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class i0 {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f366251d;

    /* renamed from: e, reason: collision with root package name */
    public static final i0 f366252e;

    /* renamed from: f, reason: collision with root package name */
    public static final i0 f366253f;

    /* renamed from: g, reason: collision with root package name */
    public static final i0 f366254g;

    /* renamed from: h, reason: collision with root package name */
    public static final i0 f366255h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ i0[] f366256i;

    static {
        i0 i0Var = new i0("Default", 0);
        f366251d = i0Var;
        i0 i0Var2 = new i0("HardRefresh", 1);
        f366252e = i0Var2;
        i0 i0Var3 = new i0("Timeout", 2);
        f366253f = i0Var3;
        i0 i0Var4 = new i0("InCacheTime", 3);
        f366254g = i0Var4;
        i0 i0Var5 = new i0("ShareRecommend", 4);
        f366255h = i0Var5;
        i0[] i0VarArr = {i0Var, i0Var2, i0Var3, i0Var4, i0Var5};
        f366256i = i0VarArr;
        wh5.b.a(i0VarArr);
    }

    public i0(String str, int i16) {
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) f366256i.clone();
    }
}
