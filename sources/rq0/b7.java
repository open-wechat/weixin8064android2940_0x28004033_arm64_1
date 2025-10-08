package rq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b7 {

    /* renamed from: d, reason: collision with root package name */
    public static final a7 f347805d;

    /* renamed from: e, reason: collision with root package name */
    public static final b7 f347806e;

    /* renamed from: f, reason: collision with root package name */
    public static final b7 f347807f;

    /* renamed from: g, reason: collision with root package name */
    public static final b7 f347808g;

    /* renamed from: h, reason: collision with root package name */
    public static final b7 f347809h;

    /* renamed from: i, reason: collision with root package name */
    public static final b7 f347810i;

    /* renamed from: m, reason: collision with root package name */
    public static final b7 f347811m;

    /* renamed from: n, reason: collision with root package name */
    public static final b7 f347812n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ b7[] f347813o;

    static {
        b7 b7Var = new b7("Uninitialized", 0);
        f347806e = b7Var;
        b7 b7Var2 = new b7("Preparing", 1);
        f347807f = b7Var2;
        b7 b7Var3 = new b7("Ready", 2);
        f347808g = b7Var3;
        b7 b7Var4 = new b7("Playing", 3);
        f347809h = b7Var4;
        b7 b7Var5 = new b7("Paused", 4);
        f347810i = b7Var5;
        b7 b7Var6 = new b7("TearingDown", 5);
        f347811m = b7Var6;
        b7 b7Var7 = new b7("Error", 6);
        f347812n = b7Var7;
        b7[] b7VarArr = {b7Var, b7Var2, b7Var3, b7Var4, b7Var5, b7Var6, b7Var7};
        f347813o = b7VarArr;
        wh5.b.a(b7VarArr);
        f347805d = new a7(null);
    }

    public b7(String str, int i16) {
    }

    public static b7 valueOf(String str) {
        return (b7) Enum.valueOf(b7.class, str);
    }

    public static b7[] values() {
        return (b7[]) f347813o.clone();
    }
}
