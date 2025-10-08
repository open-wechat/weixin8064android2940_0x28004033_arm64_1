package ld2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c0 {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f297574d;

    /* renamed from: e, reason: collision with root package name */
    public static final c0 f297575e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c0[] f297576f;

    static {
        c0 c0Var = new c0("SQUARE", 0);
        f297574d = c0Var;
        c0 c0Var2 = new c0("CIRCLE", 1);
        f297575e = c0Var2;
        c0[] c0VarArr = {c0Var, c0Var2};
        f297576f = c0VarArr;
        wh5.b.a(c0VarArr);
    }

    public c0(String str, int i16) {
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f297576f.clone();
    }
}
