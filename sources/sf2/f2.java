package sf2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class f2 {

    /* renamed from: e, reason: collision with root package name */
    public static final f2 f355343e;

    /* renamed from: f, reason: collision with root package name */
    public static final f2 f355344f;

    /* renamed from: g, reason: collision with root package name */
    public static final f2 f355345g;

    /* renamed from: h, reason: collision with root package name */
    public static final f2 f355346h;

    /* renamed from: i, reason: collision with root package name */
    public static final f2 f355347i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ f2[] f355348m;

    /* renamed from: d, reason: collision with root package name */
    public final int f355349d;

    static {
        f2 f2Var = new f2("Default", 0, 0);
        f355343e = f2Var;
        f2 f2Var2 = new f2("BigCard", 1, 1);
        f355344f = f2Var2;
        f2 f2Var3 = new f2("SmallLabel", 2, 2);
        f355345g = f2Var3;
        f2 f2Var4 = new f2("AvatarAround", 3, 3);
        f355346h = f2Var4;
        f2 f2Var5 = new f2("AdCarouse", 4, 4);
        f355347i = f2Var5;
        f2[] f2VarArr = {f2Var, f2Var2, f2Var3, f2Var4, f2Var5};
        f355348m = f2VarArr;
        wh5.b.a(f2VarArr);
    }

    public f2(String str, int i16, int i17) {
        this.f355349d = i17;
    }

    public static f2 valueOf(String str) {
        return (f2) Enum.valueOf(f2.class, str);
    }

    public static f2[] values() {
        return (f2[]) f355348m.clone();
    }
}
