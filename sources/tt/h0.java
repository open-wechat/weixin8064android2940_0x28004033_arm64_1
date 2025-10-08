package tt;

/* loaded from: classes7.dex */
public final class h0 extends Enum {

    /* renamed from: e */
    public static final g0 f366900e;

    /* renamed from: f */
    public static final h0 f366901f;

    /* renamed from: g */
    public static final h0 f366902g;

    /* renamed from: h */
    public static final h0 f366903h;

    /* renamed from: i */
    public static final /* synthetic */ h0[] f366904i;

    /* renamed from: m */
    public static final /* synthetic */ wh5.a f366905m;

    /* renamed from: d */
    public final int f366906d;

    static {
        h0 h0Var = new h0("AUTO_BACKUP", 0, 1);
        f366901f = h0Var;
        h0 h0Var2 = new h0("BACKUP", 1, 2);
        f366902g = h0Var2;
        h0 h0Var3 = new h0("RESTORE", 2, 3);
        f366903h = h0Var3;
        h0[] h0VarArr = {h0Var, h0Var2, h0Var3};
        f366904i = h0VarArr;
        f366905m = wh5.b.a(h0VarArr);
        f366900e = new g0(null);
    }

    public h0(String str, int i16, int i17) {
        super(str, i16);
        this.f366906d = i17;
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) f366904i.clone();
    }
}
