package tw4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class u9 {

    /* renamed from: d, reason: collision with root package name */
    public static final u9 f367825d;

    /* renamed from: e, reason: collision with root package name */
    public static final u9 f367826e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ u9[] f367827f;

    static {
        u9 u9Var = new u9("SMALLBox", 0);
        f367825d = u9Var;
        u9 u9Var2 = new u9("MEDIUMBox", 1);
        f367826e = u9Var2;
        u9[] u9VarArr = {u9Var, u9Var2};
        f367827f = u9VarArr;
        wh5.b.a(u9VarArr);
    }

    public u9(String str, int i16) {
    }

    public static u9 valueOf(String str) {
        return (u9) Enum.valueOf(u9.class, str);
    }

    public static u9[] values() {
        return (u9[]) f367827f.clone();
    }
}
