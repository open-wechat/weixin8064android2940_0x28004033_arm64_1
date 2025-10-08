package ff;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ e[] f228483d;

    static {
        e[] eVarArr = {new e("MATTE", 0, 0), new e("FINE_FLASH", 1, 1)};
        f228483d = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16, int i17) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f228483d.clone();
    }
}
