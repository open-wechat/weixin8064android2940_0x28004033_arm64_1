package sf2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class h5 {

    /* renamed from: d, reason: collision with root package name */
    public static final h5 f355388d;

    /* renamed from: e, reason: collision with root package name */
    public static final h5 f355389e;

    /* renamed from: f, reason: collision with root package name */
    public static final h5 f355390f;

    /* renamed from: g, reason: collision with root package name */
    public static final h5 f355391g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ h5[] f355392h;

    static {
        h5 h5Var = new h5("NoSystemPoiPermission", 0);
        f355388d = h5Var;
        h5 h5Var2 = new h5("NoBusinessPoiPermission", 1);
        f355389e = h5Var2;
        h5 h5Var3 = new h5("TeenModeForbidden", 2);
        f355390f = h5Var3;
        h5 h5Var4 = new h5("ConfigForbidden", 3);
        f355391g = h5Var4;
        h5[] h5VarArr = {h5Var, h5Var2, h5Var3, h5Var4};
        f355392h = h5VarArr;
        wh5.b.a(h5VarArr);
    }

    public h5(String str, int i16) {
    }

    public static h5 valueOf(String str) {
        return (h5) Enum.valueOf(h5.class, str);
    }

    public static h5[] values() {
        return (h5[]) f355392h.clone();
    }
}
