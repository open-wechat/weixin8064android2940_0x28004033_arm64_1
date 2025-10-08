package go3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class u0 {

    /* renamed from: e, reason: collision with root package name */
    public static final u0 f255047e;

    /* renamed from: f, reason: collision with root package name */
    public static final u0 f255048f;

    /* renamed from: g, reason: collision with root package name */
    public static final u0 f255049g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ u0[] f255050h;

    /* renamed from: d, reason: collision with root package name */
    public final int f255051d;

    static {
        u0 u0Var = new u0("OpenCameraError", 0, 1);
        f255047e = u0Var;
        u0 u0Var2 = new u0("ShowAlert", 1, 2);
        u0 u0Var3 = new u0("UserClickAlertOk", 2, 3);
        u0 u0Var4 = new u0("CameraErrorRecover", 3, 4);
        f255048f = u0Var4;
        u0 u0Var5 = new u0("ShowErrorView", 4, 5);
        f255049g = u0Var5;
        u0[] u0VarArr = {u0Var, u0Var2, u0Var3, u0Var4, u0Var5};
        f255050h = u0VarArr;
        wh5.b.a(u0VarArr);
    }

    public u0(String str, int i16, int i17) {
        this.f255051d = i17;
    }

    public static u0 valueOf(String str) {
        return (u0) Enum.valueOf(u0.class, str);
    }

    public static u0[] values() {
        return (u0[]) f255050h.clone();
    }
}
