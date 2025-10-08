package vi4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b0 {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f382819d;

    /* renamed from: e, reason: collision with root package name */
    public static final b0 f382820e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b0[] f382821f;

    static {
        b0 b0Var = new b0("Menu", 0);
        f382819d = b0Var;
        b0 b0Var2 = new b0("HelpBtn", 1);
        f382820e = b0Var2;
        b0[] b0VarArr = {b0Var, b0Var2, new b0("ChangeLang", 2)};
        f382821f = b0VarArr;
        wh5.b.a(b0VarArr);
    }

    public b0(String str, int i16) {
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) f382821f.clone();
    }
}
