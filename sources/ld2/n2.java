package ld2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class n2 {

    /* renamed from: d, reason: collision with root package name */
    public static final n2 f297721d;

    /* renamed from: e, reason: collision with root package name */
    public static final n2 f297722e;

    /* renamed from: f, reason: collision with root package name */
    public static final n2 f297723f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ n2[] f297724g;

    static {
        n2 n2Var = new n2("LEFT_TOP_TO_RIGHT_BOTTOM", 0);
        f297721d = n2Var;
        n2 n2Var2 = new n2("LEFT_TO_RIGHT", 1);
        f297722e = n2Var2;
        n2 n2Var3 = new n2("TOP_TO_BOTTOM", 2);
        f297723f = n2Var3;
        n2[] n2VarArr = {n2Var, n2Var2, n2Var3};
        f297724g = n2VarArr;
        wh5.b.a(n2VarArr);
    }

    public n2(String str, int i16) {
    }

    public static n2 valueOf(String str) {
        return (n2) Enum.valueOf(n2.class, str);
    }

    public static n2[] values() {
        return (n2[]) f297724g.clone();
    }
}
