package sf2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class o4 {

    /* renamed from: d, reason: collision with root package name */
    public static final o4 f355504d;

    /* renamed from: e, reason: collision with root package name */
    public static final o4 f355505e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o4[] f355506f;

    static {
        o4 o4Var = new o4("Show", 0);
        f355504d = o4Var;
        o4 o4Var2 = new o4("Hide", 1);
        f355505e = o4Var2;
        o4[] o4VarArr = {o4Var, o4Var2};
        f355506f = o4VarArr;
        wh5.b.a(o4VarArr);
    }

    public o4(String str, int i16) {
    }

    public static o4 valueOf(String str) {
        return (o4) Enum.valueOf(o4.class, str);
    }

    public static o4[] values() {
        return (o4[]) f355506f.clone();
    }
}
