package cj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public class f1 {

    /* renamed from: e, reason: collision with root package name */
    public static final f1 f24274e;

    /* renamed from: f, reason: collision with root package name */
    public static final f1 f24275f;

    /* renamed from: g, reason: collision with root package name */
    public static final f1 f24276g;

    /* renamed from: h, reason: collision with root package name */
    public static final f1 f24277h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ f1[] f24278i;

    /* renamed from: d, reason: collision with root package name */
    public final Object f24279d;

    static {
        f1 f1Var = new f1("NULL", 0, null);
        f24274e = f1Var;
        f1 f1Var2 = new f1("INDEX", 1, -1);
        f24275f = f1Var2;
        f1 f1Var3 = new f1("FALSE", 2, Boolean.FALSE);
        f24276g = f1Var3;
        final String str = "MAP_GET_OR_DEFAULT";
        final int i16 = 3;
        f1 f1Var4 = new f1(str, i16) { // from class: cj5.e1
        };
        f24277h = f1Var4;
        f1[] f1VarArr = {f1Var, f1Var2, f1Var3, f1Var4};
        f24278i = f1VarArr;
        wh5.b.a(f1VarArr);
    }

    public f1(String str, int i16, Object obj) {
        this.f24279d = obj;
    }

    public static f1 valueOf(String str) {
        return (f1) Enum.valueOf(f1.class, str);
    }

    public static f1[] values() {
        return (f1[]) f24278i.clone();
    }
}
