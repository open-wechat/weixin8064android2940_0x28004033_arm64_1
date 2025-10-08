package pp2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class l8 {

    /* renamed from: d, reason: collision with root package name */
    public static final l8 f329500d;

    /* renamed from: e, reason: collision with root package name */
    public static final l8 f329501e;

    /* renamed from: f, reason: collision with root package name */
    public static final l8 f329502f;

    /* renamed from: g, reason: collision with root package name */
    public static final l8 f329503g;

    /* renamed from: h, reason: collision with root package name */
    public static final l8 f329504h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ l8[] f329505i;

    static {
        l8 l8Var = new l8("FINDER_POI_FROM_TYPE_DEFAULT", 0);
        f329500d = l8Var;
        l8 l8Var2 = new l8("FINDER_POI_FROM_TYPE_SNS", 1);
        f329501e = l8Var2;
        l8 l8Var3 = new l8("FINDER_POI_FROM_TYPE_FINDER", 2);
        f329502f = l8Var3;
        l8 l8Var4 = new l8("FINDER_POI_FROM_TYPE_MV", 3);
        l8 l8Var5 = new l8("FINDER_POI_FROM_TYPE_MAP", 4);
        f329503g = l8Var5;
        l8 l8Var6 = new l8("FINDER_POI_FROM_TYPE_FORWARD_PREVIEW", 5);
        f329504h = l8Var6;
        l8[] l8VarArr = {l8Var, l8Var2, l8Var3, l8Var4, l8Var5, l8Var6};
        f329505i = l8VarArr;
        wh5.b.a(l8VarArr);
    }

    public l8(String str, int i16) {
    }

    public static l8 valueOf(String str) {
        return (l8) Enum.valueOf(l8.class, str);
    }

    public static l8[] values() {
        return (l8[]) f329505i.clone();
    }
}
