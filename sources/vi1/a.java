package vi1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f382126d;

    static {
        a[] aVarArr = {new a("UNDEFINE", 0, 0), new a("CAN_PASS", 1, 1), new a("NEED_BLOCK", 2, 2), new a("EXIST_RISK", 3, 3)};
        f382126d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f382126d.clone();
    }
}
