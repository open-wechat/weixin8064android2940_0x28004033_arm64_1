package gz2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f[] f257163d;

    static {
        f[] fVarArr = {new f("REG_RESULT_SUCCESS", 0, 1), new f("REG_RESULT_FAIL", 1, 2), new f("REG_RESULT_CANCEL", 2, 3)};
        f257163d = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16, int i17) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f257163d.clone();
    }
}
