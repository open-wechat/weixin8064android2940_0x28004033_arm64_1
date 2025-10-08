package r40;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f341900d;

    /* renamed from: e, reason: collision with root package name */
    public static final o0 f341901e;

    /* renamed from: f, reason: collision with root package name */
    public static final o0 f341902f;

    /* renamed from: g, reason: collision with root package name */
    public static final o0 f341903g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ o0[] f341904h;

    static {
        o0 o0Var = new o0("FORWARD", 0);
        f341900d = o0Var;
        o0 o0Var2 = new o0("CUSTOM_POI_FORBID_FORWARD", 1);
        f341901e = o0Var2;
        o0 o0Var3 = new o0("COPY_ADDRESS", 2);
        f341902f = o0Var3;
        o0 o0Var4 = new o0("CORRECT_POI", 3);
        f341903g = o0Var4;
        o0[] o0VarArr = {o0Var, o0Var2, o0Var3, o0Var4};
        f341904h = o0VarArr;
        wh5.b.a(o0VarArr);
    }

    public o0(String str, int i16) {
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f341904h.clone();
    }
}
