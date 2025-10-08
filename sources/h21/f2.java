package h21;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class f2 {

    /* renamed from: d, reason: collision with root package name */
    public static final f2 f258169d;

    /* renamed from: e, reason: collision with root package name */
    public static final f2 f258170e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f2[] f258171f;

    static {
        f2 f2Var = new f2("NORMAL", 0);
        f258169d = f2Var;
        f2 f2Var2 = new f2("FAKE_NATIVE", 1);
        f258170e = f2Var2;
        f2[] f2VarArr = {f2Var, f2Var2};
        f258171f = f2VarArr;
        wh5.b.a(f2VarArr);
    }

    public f2(String str, int i16) {
    }

    public static f2 valueOf(String str) {
        return (f2) Enum.valueOf(f2.class, str);
    }

    public static f2[] values() {
        return (f2[]) f258171f.clone();
    }
}
