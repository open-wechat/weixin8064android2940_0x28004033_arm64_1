package h21;

import org.chromium.support_lib_boundary.util.Features;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class q0 {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f258333d;

    /* renamed from: e, reason: collision with root package name */
    public static final q0 f258334e;

    /* renamed from: f, reason: collision with root package name */
    public static final q0 f258335f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ q0[] f258336g;

    static {
        q0 q0Var = new q0("NORMAL", 0);
        f258333d = q0Var;
        q0 q0Var2 = new q0("FORCE_LIGHT", 1);
        f258334e = q0Var2;
        q0 q0Var3 = new q0(Features.FORCE_DARK, 2);
        f258335f = q0Var3;
        q0[] q0VarArr = {q0Var, q0Var2, q0Var3};
        f258336g = q0VarArr;
        wh5.b.a(q0VarArr);
    }

    public q0(String str, int i16) {
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) f258336g.clone();
    }
}
