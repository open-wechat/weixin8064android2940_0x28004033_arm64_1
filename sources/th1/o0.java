package th1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f364507d;

    /* renamed from: e, reason: collision with root package name */
    public static final o0 f364508e;

    /* renamed from: f, reason: collision with root package name */
    public static final o0 f364509f;

    /* renamed from: g, reason: collision with root package name */
    public static final o0 f364510g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ o0[] f364511h;

    static {
        o0 o0Var = new o0("New2Old", 0);
        f364507d = o0Var;
        o0 o0Var2 = new o0("Old2New", 1);
        f364508e = o0Var2;
        o0 o0Var3 = new o0("Big2Small", 2);
        f364509f = o0Var3;
        o0 o0Var4 = new o0("Small2Big", 3);
        f364510g = o0Var4;
        o0[] o0VarArr = {o0Var, o0Var2, o0Var3, o0Var4};
        f364511h = o0VarArr;
        wh5.b.a(o0VarArr);
    }

    public o0(String str, int i16) {
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f364511h.clone();
    }
}
