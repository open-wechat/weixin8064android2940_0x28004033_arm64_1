package ix4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class h0 {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f275001d;

    /* renamed from: e, reason: collision with root package name */
    public static final h0 f275002e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ h0[] f275003f;

    static {
        h0 h0Var = new h0("STOPPED", 0);
        f275001d = h0Var;
        h0 h0Var2 = new h0("COLLECTING", 1);
        f275002e = h0Var2;
        h0[] h0VarArr = {h0Var, h0Var2};
        f275003f = h0VarArr;
        wh5.b.a(h0VarArr);
    }

    public h0(String str, int i16) {
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) f275003f.clone();
    }
}
