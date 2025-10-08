package tt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a0 {

    /* renamed from: e, reason: collision with root package name */
    public static final a0 f366863e;

    /* renamed from: f, reason: collision with root package name */
    public static final a0 f366864f;

    /* renamed from: g, reason: collision with root package name */
    public static final a0 f366865g;

    /* renamed from: h, reason: collision with root package name */
    public static final a0 f366866h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ a0[] f366867i;

    /* renamed from: d, reason: collision with root package name */
    public final int f366868d;

    static {
        a0 a0Var = new a0("NONE", 0, -1, "");
        a0 a0Var2 = new a0("HOME", 1, 0, "home");
        f366863e = a0Var2;
        a0 a0Var3 = new a0("DEVICE", 2, 1, "select_device");
        f366864f = a0Var3;
        a0 a0Var4 = new a0("DETAIL", 3, 2, "edit_package");
        f366865g = a0Var4;
        a0 a0Var5 = new a0("RESTORE", 4, 3, "import_package");
        f366866h = a0Var5;
        a0[] a0VarArr = {a0Var, a0Var2, a0Var3, a0Var4, a0Var5};
        f366867i = a0VarArr;
        wh5.b.a(a0VarArr);
    }

    public a0(String str, int i16, int i17, String str2) {
        this.f366868d = i17;
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f366867i.clone();
    }
}
