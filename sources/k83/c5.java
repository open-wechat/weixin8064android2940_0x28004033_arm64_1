package k83;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class c5 {

    /* renamed from: d, reason: collision with root package name */
    public static final c5 f287326d;

    /* renamed from: e, reason: collision with root package name */
    public static final c5 f287327e;

    /* renamed from: f, reason: collision with root package name */
    public static final c5 f287328f;

    /* renamed from: g, reason: collision with root package name */
    public static final c5 f287329g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ c5[] f287330h;

    static {
        c5 c5Var = new c5("Avatar", 0);
        f287326d = c5Var;
        c5 c5Var2 = new c5("Video", 1);
        f287327e = c5Var2;
        c5 c5Var3 = new c5("ScreenCast", 2);
        f287328f = c5Var3;
        c5 c5Var4 = new c5("None", 3);
        f287329g = c5Var4;
        c5[] c5VarArr = {c5Var, c5Var2, c5Var3, c5Var4};
        f287330h = c5VarArr;
        wh5.b.a(c5VarArr);
    }

    public c5(String str, int i16) {
    }

    public static c5 valueOf(String str) {
        return (c5) Enum.valueOf(c5.class, str);
    }

    public static c5[] values() {
        return (c5[]) f287330h.clone();
    }
}
