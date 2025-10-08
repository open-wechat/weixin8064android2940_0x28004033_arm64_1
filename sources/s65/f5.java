package s65;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class f5 {

    /* renamed from: d, reason: collision with root package name */
    public static final f5 f352438d;

    /* renamed from: e, reason: collision with root package name */
    public static final f5 f352439e;

    /* renamed from: f, reason: collision with root package name */
    public static final f5 f352440f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f5[] f352441g;

    static {
        f5 f5Var = new f5("MODE_NONE", 0);
        f352438d = f5Var;
        f5 f5Var2 = new f5("MODE_EDIT", 1);
        f352439e = f5Var2;
        f5 f5Var3 = new f5("MODE_BOTTOM_DELETE", 2);
        f352440f = f5Var3;
        f5[] f5VarArr = {f5Var, f5Var2, f5Var3};
        f352441g = f5VarArr;
        wh5.b.a(f5VarArr);
    }

    public f5(String str, int i16) {
    }

    public static f5 valueOf(String str) {
        return (f5) Enum.valueOf(f5.class, str);
    }

    public static f5[] values() {
        return (f5[]) f352441g.clone();
    }
}
