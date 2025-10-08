package qe0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class z0 {

    /* renamed from: d, reason: collision with root package name */
    public static final z0 f336001d;

    /* renamed from: e, reason: collision with root package name */
    public static final z0 f336002e;

    /* renamed from: f, reason: collision with root package name */
    public static final z0 f336003f;

    /* renamed from: g, reason: collision with root package name */
    public static final z0 f336004g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ z0[] f336005h;

    static {
        z0 z0Var = new z0("NONE", 0);
        f336001d = z0Var;
        z0 z0Var2 = new z0("MOSAIC", 1);
        f336002e = z0Var2;
        z0 z0Var3 = new z0("MOSAIC_DOODLE", 2);
        f336003f = z0Var3;
        z0 z0Var4 = new z0("MOSAIC_ERASER", 3);
        f336004g = z0Var4;
        z0[] z0VarArr = {z0Var, z0Var2, z0Var3, z0Var4};
        f336005h = z0VarArr;
        wh5.b.a(z0VarArr);
    }

    public z0(String str, int i16) {
    }

    public static z0 valueOf(String str) {
        return (z0) Enum.valueOf(z0.class, str);
    }

    public static z0[] values() {
        return (z0[]) f336005h.clone();
    }
}
