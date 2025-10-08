package xc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b[] f422332d;

    static {
        b[] bVarArr = {new b("LIVE_SQUARE", 0, 13), new b("LIVE_PERSONAL_CENTER", 1, 14)};
        f422332d = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f422332d.clone();
    }
}
