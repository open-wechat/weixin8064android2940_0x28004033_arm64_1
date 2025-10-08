package bd0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class b0 {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f14215d;

    /* renamed from: e, reason: collision with root package name */
    public static final b0 f14216e;

    /* renamed from: f, reason: collision with root package name */
    public static final b0 f14217f;

    /* renamed from: g, reason: collision with root package name */
    public static final b0 f14218g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b0[] f14219h;

    static {
        b0 b0Var = new b0("NONE", 0);
        f14215d = b0Var;
        b0 b0Var2 = new b0("LEFT", 1);
        f14216e = b0Var2;
        b0 b0Var3 = new b0("RIGHT", 2);
        f14217f = b0Var3;
        b0 b0Var4 = new b0("BOTH", 3);
        f14218g = b0Var4;
        b0[] b0VarArr = {b0Var, b0Var2, b0Var3, b0Var4};
        f14219h = b0VarArr;
        wh5.b.a(b0VarArr);
    }

    public b0(String str, int i16) {
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) f14219h.clone();
    }
}
