package ff;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final a f228452e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f228453f;

    /* renamed from: d, reason: collision with root package name */
    public final int f228454d;

    static {
        b[] bVarArr = {new b("NORMAL", 0, 0), new b("DARKEN", 1, 1), new b("MULTIPLY", 2, 2), new b("COLORBURN", 3, 3), new b("LINEARBURN", 4, 4), new b("DARKERCOLOR", 5, 5), new b("LIGHTEN", 6, 6), new b("SCREEN", 7, 7), new b("COLODDODGE", 8, 8), new b("LINEARDODGE", 9, 9), new b("LIGHTCOLOR", 10, 10), new b("OVERLAY", 11, 11), new b("SOFTLIGHT", 12, 12), new b("HARDLIGHT", 13, 13), new b("VIVIDLIGHT", 14, 14), new b("LINEARLIGHT", 15, 15), new b("PINLIGHT", 16, 16), new b("HARDMIX", 17, 17), new b("DIFFERENCE", 18, 18), new b("EXCLUSION", 19, 19), new b("SUBTRACT", 20, 20), new b("DIVIDE", 21, 21), new b("HUE", 22, 22), new b("SATURATION", 23, 23), new b("LUMINOSITY", 24, 24)};
        f228453f = bVarArr;
        wh5.b.a(bVarArr);
        f228452e = new a(null);
    }

    public b(String str, int i16, int i17) {
        this.f228454d = i17;
    }

    public static final b a(int i16) {
        f228452e.getClass();
        for (b bVar : values()) {
            if (i16 == bVar.f228454d) {
                return bVar;
            }
        }
        return null;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f228453f.clone();
    }
}
