package cj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class d1 {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f24268d;

    /* renamed from: e, reason: collision with root package name */
    public static final d1 f24269e;

    /* renamed from: f, reason: collision with root package name */
    public static final d1 f24270f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d1[] f24271g;

    static {
        d1 d1Var = new d1("ONE_COLLECTION_PARAMETER", 0, "Ljava/util/Collection<+Ljava/lang/Object;>;", false);
        f24268d = d1Var;
        d1 d1Var2 = new d1("OBJECT_PARAMETER_NON_GENERIC", 1, null, true);
        f24269e = d1Var2;
        d1 d1Var3 = new d1("OBJECT_PARAMETER_GENERIC", 2, "Ljava/lang/Object;", true);
        f24270f = d1Var3;
        d1[] d1VarArr = {d1Var, d1Var2, d1Var3};
        f24271g = d1VarArr;
        wh5.b.a(d1VarArr);
    }

    public d1(String str, int i16, String str2, boolean z16) {
    }

    public static d1 valueOf(String str) {
        return (d1) Enum.valueOf(d1.class, str);
    }

    public static d1[] values() {
        return (d1[]) f24271g.clone();
    }
}
