package md2;

import org.chromium.support_lib_boundary.util.Features;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class n4 {

    /* renamed from: d, reason: collision with root package name */
    public static final n4 f304134d;

    /* renamed from: e, reason: collision with root package name */
    public static final n4 f304135e;

    /* renamed from: f, reason: collision with root package name */
    public static final n4 f304136f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ n4[] f304137g;

    static {
        n4 n4Var = new n4("AUTO", 0);
        f304134d = n4Var;
        n4 n4Var2 = new n4(Features.FORCE_DARK, 1);
        f304135e = n4Var2;
        n4 n4Var3 = new n4("FORCE_LIGHT", 2);
        f304136f = n4Var3;
        n4[] n4VarArr = {n4Var, n4Var2, n4Var3};
        f304137g = n4VarArr;
        wh5.b.a(n4VarArr);
    }

    public n4(String str, int i16) {
    }

    public static n4 valueOf(String str) {
        return (n4) Enum.valueOf(n4.class, str);
    }

    public static n4[] values() {
        return (n4[]) f304137g.clone();
    }
}
