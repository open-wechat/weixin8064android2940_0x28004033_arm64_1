package cj2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class e0 {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f24063d;

    /* renamed from: e, reason: collision with root package name */
    public static final e0 f24064e;

    /* renamed from: f, reason: collision with root package name */
    public static final e0 f24065f;

    /* renamed from: g, reason: collision with root package name */
    public static final e0 f24066g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ e0[] f24067h;

    static {
        e0 e0Var = new e0("LOADING", 0);
        f24063d = e0Var;
        e0 e0Var2 = new e0("DISABLE", 1);
        f24064e = e0Var2;
        e0 e0Var3 = new e0("INVALID", 2);
        f24065f = e0Var3;
        e0 e0Var4 = new e0("OK", 3);
        f24066g = e0Var4;
        e0[] e0VarArr = {e0Var, e0Var2, e0Var3, e0Var4};
        f24067h = e0VarArr;
        wh5.b.a(e0VarArr);
    }

    public e0(String str, int i16) {
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) f24067h.clone();
    }
}
