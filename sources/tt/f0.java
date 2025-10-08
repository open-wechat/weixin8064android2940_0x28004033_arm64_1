package tt;

/* loaded from: classes7.dex */
public final class f0 extends Enum {

    /* renamed from: e */
    public static final e0 f366888e;

    /* renamed from: f */
    public static final f0 f366889f;

    /* renamed from: g */
    public static final f0 f366890g;

    /* renamed from: h */
    public static final f0 f366891h;

    /* renamed from: i */
    public static final f0 f366892i;

    /* renamed from: m */
    public static final f0 f366893m;

    /* renamed from: n */
    public static final f0 f366894n;

    /* renamed from: o */
    public static final /* synthetic */ f0[] f366895o;

    /* renamed from: p */
    public static final /* synthetic */ wh5.a f366896p;

    /* renamed from: d */
    public final int f366897d;

    static {
        f0 f0Var = new f0("STATUS_NORMAL", 0, 0);
        f366889f = f0Var;
        f0 f0Var2 = new f0("STATUS_ERROR", 1, 1);
        f366890g = f0Var2;
        f0 f0Var3 = new f0("STATUS_PREPARING", 2, 2);
        f366891h = f0Var3;
        f0 f0Var4 = new f0("STATUS_RUNNING", 3, 3);
        f366892i = f0Var4;
        f0 f0Var5 = new f0("STATUS_IMPORTING", 4, 4);
        f366893m = f0Var5;
        f0 f0Var6 = new f0("STATUS_DELETING", 5, 5);
        f366894n = f0Var6;
        f0[] f0VarArr = {f0Var, f0Var2, f0Var3, f0Var4, f0Var5, f0Var6};
        f366895o = f0VarArr;
        f366896p = wh5.b.a(f0VarArr);
        f366888e = new e0(null);
    }

    public f0(String str, int i16, int i17) {
        super(str, i16);
        this.f366897d = i17;
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) f366895o.clone();
    }
}
