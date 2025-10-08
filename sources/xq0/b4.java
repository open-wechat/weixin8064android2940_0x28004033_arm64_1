package xq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b4 {

    /* renamed from: d, reason: collision with root package name */
    public static final b4 f426247d;

    /* renamed from: e, reason: collision with root package name */
    public static final b4 f426248e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b4[] f426249f;

    static {
        b4 b4Var = new b4("None", 0);
        f426247d = b4Var;
        b4 b4Var2 = new b4("CameraCapture", 1);
        b4 b4Var3 = new b4("AlbumImport", 2);
        f426248e = b4Var3;
        b4[] b4VarArr = {b4Var, b4Var2, b4Var3};
        f426249f = b4VarArr;
        wh5.b.a(b4VarArr);
    }

    public b4(String str, int i16) {
    }

    public static b4 valueOf(String str) {
        return (b4) Enum.valueOf(b4.class, str);
    }

    public static b4[] values() {
        return (b4[]) f426249f.clone();
    }
}
