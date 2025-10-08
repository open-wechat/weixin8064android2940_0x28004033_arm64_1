package pp2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class u9 {

    /* renamed from: d, reason: collision with root package name */
    public static final u9 f329595d;

    /* renamed from: e, reason: collision with root package name */
    public static final u9 f329596e;

    /* renamed from: f, reason: collision with root package name */
    public static final u9 f329597f;

    /* renamed from: g, reason: collision with root package name */
    public static final u9 f329598g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ u9[] f329599h;

    static {
        u9 u9Var = new u9("RECEIVE", 0);
        f329595d = u9Var;
        u9 u9Var2 = new u9("GET_SESSION_ID", 1);
        f329596e = u9Var2;
        u9 u9Var3 = new u9("SELF_REPLY", 2);
        f329597f = u9Var3;
        u9 u9Var4 = new u9("FOR_TEST", 3);
        f329598g = u9Var4;
        u9[] u9VarArr = {u9Var, u9Var2, u9Var3, u9Var4};
        f329599h = u9VarArr;
        wh5.b.a(u9VarArr);
    }

    public u9(String str, int i16) {
    }

    public static u9 valueOf(String str) {
        return (u9) Enum.valueOf(u9.class, str);
    }

    public static u9[] values() {
        return (u9[]) f329599h.clone();
    }
}
