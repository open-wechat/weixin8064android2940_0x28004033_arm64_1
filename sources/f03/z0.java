package f03;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class z0 {

    /* renamed from: d, reason: collision with root package name */
    public static final z0 f224929d;

    /* renamed from: e, reason: collision with root package name */
    public static final z0 f224930e;

    /* renamed from: f, reason: collision with root package name */
    public static final z0 f224931f;

    /* renamed from: g, reason: collision with root package name */
    public static final z0 f224932g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ z0[] f224933h;

    static {
        z0 z0Var = new z0("SM2_WITH_MD5", 0);
        f224929d = z0Var;
        z0 z0Var2 = new z0("SM2_WITH_PBKDF2", 1);
        f224930e = z0Var2;
        z0 z0Var3 = new z0("HKSOFT_MD5", 2);
        f224931f = z0Var3;
        z0 z0Var4 = new z0("HKSOFT_PBKDF2", 3);
        f224932g = z0Var4;
        z0[] z0VarArr = {z0Var, z0Var2, z0Var3, z0Var4};
        f224933h = z0VarArr;
        wh5.b.a(z0VarArr);
    }

    public z0(String str, int i16) {
    }

    public static z0 valueOf(String str) {
        return (z0) Enum.valueOf(z0.class, str);
    }

    public static z0[] values() {
        return (z0[]) f224933h.clone();
    }
}
