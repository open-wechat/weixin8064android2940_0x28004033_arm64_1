package vj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public abstract class o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f383636d;

    /* renamed from: e, reason: collision with root package name */
    public static final o0 f383637e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o0[] f383638f;

    static {
        final String str = "PLAIN";
        final int i16 = 0;
        o0 o0Var = new o0(str, i16) { // from class: vj5.n0
            @Override // vj5.o0
            public String a(String string) {
                kotlin.jvm.internal.o.g(string, "string");
                return string;
            }
        };
        f383636d = o0Var;
        final String str2 = "HTML";
        final int i17 = 1;
        o0 o0Var2 = new o0(str2, i17) { // from class: vj5.m0
            @Override // vj5.o0
            public String a(String string) {
                kotlin.jvm.internal.o.g(string, "string");
                return wk5.i0.r(wk5.i0.r(string, "<", "&lt;", false), ">", "&gt;", false);
            }
        };
        f383637e = o0Var2;
        o0[] o0VarArr = {o0Var, o0Var2};
        f383638f = o0VarArr;
        wh5.b.a(o0VarArr);
    }

    public o0(String str, int i16, kotlin.jvm.internal.i iVar) {
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f383638f.clone();
    }

    public abstract String a(String str);
}
