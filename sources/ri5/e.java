package ri5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final d f346425d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e[] f346426e;

    static {
        e[] eVarArr = {new e("Function", 0), new e("SuspendFunction", 1), new e("KFunction", 2), new e("KSuspendFunction", 3), new e("UNKNOWN", 4)};
        f346426e = eVarArr;
        wh5.b.a(eVarArr);
        f346425d = new d(null);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f346426e.clone();
    }
}
