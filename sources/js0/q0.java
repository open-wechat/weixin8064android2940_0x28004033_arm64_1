package js0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class q0 {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f283685d;

    /* renamed from: e, reason: collision with root package name */
    public static final q0 f283686e;

    /* renamed from: f, reason: collision with root package name */
    public static final q0 f283687f;

    /* renamed from: g, reason: collision with root package name */
    public static final q0 f283688g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ q0[] f283689h;

    static {
        q0 q0Var = new q0("UNINITIALIZED", 0);
        f283685d = q0Var;
        q0 q0Var2 = new q0("INITIALIZING", 1);
        f283686e = q0Var2;
        q0 q0Var3 = new q0("INITIALIZED", 2);
        f283687f = q0Var3;
        q0 q0Var4 = new q0("RELEASING", 3);
        f283688g = q0Var4;
        q0[] q0VarArr = {q0Var, q0Var2, q0Var3, q0Var4};
        f283689h = q0VarArr;
        wh5.b.a(q0VarArr);
    }

    public q0(String str, int i16) {
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) f283689h.clone();
    }
}
