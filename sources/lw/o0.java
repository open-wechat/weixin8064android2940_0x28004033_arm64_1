package lw;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class o0 {

    /* renamed from: e, reason: collision with root package name */
    public static final o0 f301156e;

    /* renamed from: f, reason: collision with root package name */
    public static final o0 f301157f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o0[] f301158g;

    /* renamed from: d, reason: collision with root package name */
    public final long f301159d;

    static {
        o0 o0Var = new o0("SELF_MESSAGE", 0, 1L);
        f301156e = o0Var;
        o0 o0Var2 = new o0("OTHERS_MESSAGE", 1, 2L);
        f301157f = o0Var2;
        o0[] o0VarArr = {o0Var, o0Var2};
        f301158g = o0VarArr;
        wh5.b.a(o0VarArr);
    }

    public o0(String str, int i16, long j16) {
        this.f301159d = j16;
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f301158g.clone();
    }
}
