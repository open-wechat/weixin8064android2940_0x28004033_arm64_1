package vi1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b[] f382128d;

    static {
        b[] bVarArr = {new b("UNDEFINE", 0, 0), new b("END", 1, 1), new b("PASS", 2, 2)};
        f382128d = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f382128d.clone();
    }
}
