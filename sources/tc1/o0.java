package tc1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f363537d;

    /* renamed from: e, reason: collision with root package name */
    public static final o0 f363538e;

    /* renamed from: f, reason: collision with root package name */
    public static final o0 f363539f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o0[] f363540g;

    static {
        o0 o0Var = new o0("DOING", 0);
        f363537d = o0Var;
        o0 o0Var2 = new o0("SUCCESS", 1);
        f363538e = o0Var2;
        o0 o0Var3 = new o0("FAILURE", 2);
        f363539f = o0Var3;
        o0[] o0VarArr = {o0Var, o0Var2, o0Var3};
        f363540g = o0VarArr;
        wh5.b.a(o0VarArr);
    }

    public o0(String str, int i16) {
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f363540g.clone();
    }
}
