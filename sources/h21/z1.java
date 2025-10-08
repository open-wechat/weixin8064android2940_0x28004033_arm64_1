package h21;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class z1 {

    /* renamed from: d, reason: collision with root package name */
    public static final z1 f258424d;

    /* renamed from: e, reason: collision with root package name */
    public static final z1 f258425e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ z1[] f258426f;

    static {
        z1 z1Var = new z1("POPUP", 0);
        f258424d = z1Var;
        z1 z1Var2 = new z1("SLIDE", 1);
        f258425e = z1Var2;
        z1[] z1VarArr = {z1Var, z1Var2};
        f258426f = z1VarArr;
        wh5.b.a(z1VarArr);
    }

    public z1(String str, int i16) {
    }

    public static z1 valueOf(String str) {
        return (z1) Enum.valueOf(z1.class, str);
    }

    public static z1[] values() {
        return (z1[]) f258426f.clone();
    }
}
