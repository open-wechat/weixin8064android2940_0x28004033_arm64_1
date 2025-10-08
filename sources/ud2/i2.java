package ud2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class i2 {

    /* renamed from: e, reason: collision with root package name */
    public static final h2 f372282e;

    /* renamed from: f, reason: collision with root package name */
    public static final i2[] f372283f;

    /* renamed from: g, reason: collision with root package name */
    public static final i2 f372284g;

    /* renamed from: h, reason: collision with root package name */
    public static final i2 f372285h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ i2[] f372286i;

    /* renamed from: d, reason: collision with root package name */
    public final int f372287d;

    static {
        i2 i2Var = new i2("SIZE_NORMAL", 0, 0);
        f372284g = i2Var;
        i2 i2Var2 = new i2("SIZE_LARGE", 1, 1);
        f372285h = i2Var2;
        i2[] i2VarArr = {i2Var, i2Var2, new i2("SIZE_SMALL", 2, 2)};
        f372286i = i2VarArr;
        wh5.b.a(i2VarArr);
        f372282e = new h2(null);
        f372283f = values();
    }

    public i2(String str, int i16, int i17) {
        this.f372287d = i17;
    }

    public static i2 valueOf(String str) {
        return (i2) Enum.valueOf(i2.class, str);
    }

    public static i2[] values() {
        return (i2[]) f372286i.clone();
    }
}
