package ki5;

/* loaded from: classes14.dex */
public final class b0 extends Enum {

    /* renamed from: d */
    public static final b0 f290482d;

    /* renamed from: e */
    public static final b0 f290483e;

    /* renamed from: f */
    public static final b0 f290484f;

    /* renamed from: g */
    public static final b0 f290485g;

    /* renamed from: h */
    public static final /* synthetic */ b0[] f290486h;

    static {
        b0 b0Var = new b0("PUBLIC", 0);
        f290482d = b0Var;
        b0 b0Var2 = new b0("PROTECTED", 1);
        f290483e = b0Var2;
        b0 b0Var3 = new b0("INTERNAL", 2);
        f290484f = b0Var3;
        b0 b0Var4 = new b0("PRIVATE", 3);
        f290485g = b0Var4;
        b0[] b0VarArr = {b0Var, b0Var2, b0Var3, b0Var4};
        f290486h = b0VarArr;
        wh5.b.a(b0VarArr);
    }

    public b0(String str, int i16) {
        super(str, i16);
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) f290486h.clone();
    }
}
