package vj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f383630d;

    /* renamed from: e, reason: collision with root package name */
    public static final l0 f383631e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l0[] f383632f;

    static {
        l0 l0Var = new l0("PRETTY", 0);
        l0 l0Var2 = new l0("DEBUG", 1);
        f383630d = l0Var2;
        l0 l0Var3 = new l0("NONE", 2);
        f383631e = l0Var3;
        l0[] l0VarArr = {l0Var, l0Var2, l0Var3};
        f383632f = l0VarArr;
        wh5.b.a(l0VarArr);
    }

    public l0(String str, int i16) {
    }

    public static l0 valueOf(String str) {
        return (l0) Enum.valueOf(l0.class, str);
    }

    public static l0[] values() {
        return (l0[]) f383632f.clone();
    }
}
