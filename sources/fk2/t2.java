package fk2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class t2 {

    /* renamed from: e, reason: collision with root package name */
    public static final t2 f230636e;

    /* renamed from: f, reason: collision with root package name */
    public static final t2 f230637f;

    /* renamed from: g, reason: collision with root package name */
    public static final t2 f230638g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ t2[] f230639h;

    /* renamed from: d, reason: collision with root package name */
    public final int f230640d;

    static {
        t2 t2Var = new t2("PULL", 0, 1);
        f230636e = t2Var;
        t2 t2Var2 = new t2("STATUSBAR", 1, 2);
        t2 t2Var3 = new t2("DOUBLECLICK", 2, 3);
        f230637f = t2Var3;
        t2 t2Var4 = new t2("REFRESHCLICK", 3, 4);
        f230638g = t2Var4;
        t2[] t2VarArr = {t2Var, t2Var2, t2Var3, t2Var4};
        f230639h = t2VarArr;
        wh5.b.a(t2VarArr);
    }

    public t2(String str, int i16, int i17) {
        this.f230640d = i17;
    }

    public static t2 valueOf(String str) {
        return (t2) Enum.valueOf(t2.class, str);
    }

    public static t2[] values() {
        return (t2[]) f230639h.clone();
    }
}
