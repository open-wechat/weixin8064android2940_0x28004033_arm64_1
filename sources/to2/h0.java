package to2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class h0 {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f366240d;

    /* renamed from: e, reason: collision with root package name */
    public static final h0 f366241e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ h0[] f366242f;

    static {
        h0 h0Var = new h0("SOURCE_EXIT", 0);
        f366240d = h0Var;
        h0 h0Var2 = new h0("SOURCE_RED_DOT", 1);
        h0 h0Var3 = new h0("SOURCE_RESET", 2);
        f366241e = h0Var3;
        h0[] h0VarArr = {h0Var, h0Var2, h0Var3, new h0("SOURCE_MULTI_TAB_NEW", 3), new h0("SOURCE_RED_DOT_REVOKE", 4)};
        f366242f = h0VarArr;
        wh5.b.a(h0VarArr);
    }

    public h0(String str, int i16) {
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) f366242f.clone();
    }
}
