package md2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class s4 {

    /* renamed from: d, reason: collision with root package name */
    public static final s4 f304190d;

    /* renamed from: e, reason: collision with root package name */
    public static final s4 f304191e;

    /* renamed from: f, reason: collision with root package name */
    public static final s4 f304192f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ s4[] f304193g;

    static {
        s4 s4Var = new s4("NORMAL_TYPE", 0, 1);
        f304190d = s4Var;
        s4 s4Var2 = new s4("FACE_TYPE", 1, 2);
        f304191e = s4Var2;
        s4 s4Var3 = new s4("LICENSE_TYPE", 2, 3);
        f304192f = s4Var3;
        s4[] s4VarArr = {s4Var, s4Var2, s4Var3};
        f304193g = s4VarArr;
        wh5.b.a(s4VarArr);
    }

    public s4(String str, int i16, int i17) {
    }

    public static s4 valueOf(String str) {
        return (s4) Enum.valueOf(s4.class, str);
    }

    public static s4[] values() {
        return (s4[]) f304193g.clone();
    }
}
