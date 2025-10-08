package dj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class d0 {

    /* renamed from: e, reason: collision with root package name */
    public static final d0 f211817e;

    /* renamed from: f, reason: collision with root package name */
    public static final d0 f211818f;

    /* renamed from: g, reason: collision with root package name */
    public static final d0 f211819g;

    /* renamed from: h, reason: collision with root package name */
    public static final d0 f211820h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ d0[] f211821i;

    /* renamed from: d, reason: collision with root package name */
    public final int f211822d;

    static {
        d0 d0Var = new d0("Show", 0, 0);
        d0 d0Var2 = new d0("Installed", 1, 1);
        f211817e = d0Var2;
        d0 d0Var3 = new d0("NotInstalled", 2, 2);
        f211818f = d0Var3;
        d0 d0Var4 = new d0("LowVersion", 3, 3);
        f211819g = d0Var4;
        d0 d0Var5 = new d0("CustomSwitchClose", 4, 4);
        f211820h = d0Var5;
        d0[] d0VarArr = {d0Var, d0Var2, d0Var3, d0Var4, d0Var5, new d0("Else", 5, 100)};
        f211821i = d0VarArr;
        wh5.b.a(d0VarArr);
    }

    public d0(String str, int i16, int i17) {
        this.f211822d = i17;
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) f211821i.clone();
    }
}
