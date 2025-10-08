package od2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class w6 {

    /* renamed from: d, reason: collision with root package name */
    public static final w6 f318660d;

    /* renamed from: e, reason: collision with root package name */
    public static final w6 f318661e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ w6[] f318662f;

    static {
        w6 w6Var = new w6("ITEM", 0);
        f318660d = w6Var;
        w6 w6Var2 = new w6("FOOTER", 1);
        f318661e = w6Var2;
        w6[] w6VarArr = {w6Var, w6Var2};
        f318662f = w6VarArr;
        wh5.b.a(w6VarArr);
    }

    public w6(String str, int i16) {
    }

    public static w6 valueOf(String str) {
        return (w6) Enum.valueOf(w6.class, str);
    }

    public static w6[] values() {
        return (w6[]) f318662f.clone();
    }
}
