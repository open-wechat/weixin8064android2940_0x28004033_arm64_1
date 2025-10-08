package t65;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class x0 {

    /* renamed from: d, reason: collision with root package name */
    public static final x0 f361920d;

    /* renamed from: e, reason: collision with root package name */
    public static final x0 f361921e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ x0[] f361922f;

    static {
        x0 x0Var = new x0("CUR_STATE_PREVIEW", 0);
        f361920d = x0Var;
        x0 x0Var2 = new x0("CUR_STATE_RUNNING", 1);
        f361921e = x0Var2;
        x0[] x0VarArr = {x0Var, x0Var2};
        f361922f = x0VarArr;
        wh5.b.a(x0VarArr);
    }

    public x0(String str, int i16) {
    }

    public static x0 valueOf(String str) {
        return (x0) Enum.valueOf(x0.class, str);
    }

    public static x0[] values() {
        return (x0[]) f361922f.clone();
    }
}
