package dj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c0 {

    /* renamed from: e, reason: collision with root package name */
    public static final c0 f211811e;

    /* renamed from: f, reason: collision with root package name */
    public static final c0 f211812f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c0[] f211813g;

    /* renamed from: d, reason: collision with root package name */
    public final int f211814d;

    static {
        c0 c0Var = new c0("EnterForeground", 0, 1);
        f211811e = c0Var;
        c0 c0Var2 = new c0("GetAdInfo", 1, 2);
        f211812f = c0Var2;
        c0[] c0VarArr = {c0Var, c0Var2, new c0("Debug", 2, 3)};
        f211813g = c0VarArr;
        wh5.b.a(c0VarArr);
    }

    public c0(String str, int i16, int i17) {
        this.f211814d = i17;
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f211813g.clone();
    }
}
