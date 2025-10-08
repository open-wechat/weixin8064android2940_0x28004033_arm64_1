package gu;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class h0 {

    /* renamed from: e, reason: collision with root package name */
    public static final h0 f255935e;

    /* renamed from: f, reason: collision with root package name */
    public static final h0 f255936f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ h0[] f255937g;

    /* renamed from: d, reason: collision with root package name */
    public final int f255938d;

    static {
        h0 h0Var = new h0("REDDOT_REPORT_ACT_TYPE_EXPOSE_BOX", 0, 1);
        f255935e = h0Var;
        h0 h0Var2 = new h0("REDDOT_REPORT_ACT_TYPE_ENTER_BOX", 1, 2);
        f255936f = h0Var2;
        h0[] h0VarArr = {h0Var, h0Var2};
        f255937g = h0VarArr;
        wh5.b.a(h0VarArr);
    }

    public h0(String str, int i16, int i17) {
        this.f255938d = i17;
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) f255937g.clone();
    }
}
