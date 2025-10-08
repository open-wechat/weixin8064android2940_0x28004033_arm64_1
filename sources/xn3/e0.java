package xn3;

/* loaded from: classes6.dex */
public final class e0 extends Enum {

    /* renamed from: d */
    public static final e0 f425533d;

    /* renamed from: e */
    public static final e0 f425534e;

    /* renamed from: f */
    public static final /* synthetic */ e0[] f425535f;

    static {
        e0 e0Var = new e0("NoResult", 0);
        f425533d = e0Var;
        e0 e0Var2 = new e0("NoModel", 1);
        f425534e = e0Var2;
        e0[] e0VarArr = {e0Var, e0Var2};
        f425535f = e0VarArr;
        wh5.b.a(e0VarArr);
    }

    public e0(String str, int i16) {
        super(str, i16);
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) f425535f.clone();
    }
}
