package vi4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class q0 {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f382892d;

    /* renamed from: e, reason: collision with root package name */
    public static final q0 f382893e;

    /* renamed from: f, reason: collision with root package name */
    public static final q0 f382894f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ q0[] f382895g;

    static {
        q0 q0Var = new q0("Hide", 0);
        f382892d = q0Var;
        q0 q0Var2 = new q0("DoingTrans", 1);
        f382893e = q0Var2;
        q0 q0Var3 = new q0("DoneTrans", 2);
        f382894f = q0Var3;
        q0[] q0VarArr = {q0Var, q0Var2, q0Var3, new q0("NoNeedTrans", 3)};
        f382895g = q0VarArr;
        wh5.b.a(q0VarArr);
    }

    public q0(String str, int i16) {
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) f382895g.clone();
    }
}
