package b92;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f13339d;

    /* renamed from: e, reason: collision with root package name */
    public static final o0 f13340e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o0[] f13341f;

    static {
        o0 o0Var = new o0("GOOD", 0);
        f13339d = o0Var;
        o0 o0Var2 = new o0("PERFECT", 1);
        f13340e = o0Var2;
        o0[] o0VarArr = {o0Var, o0Var2};
        f13341f = o0VarArr;
        wh5.b.a(o0VarArr);
    }

    public o0(String str, int i16) {
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f13341f.clone();
    }
}
