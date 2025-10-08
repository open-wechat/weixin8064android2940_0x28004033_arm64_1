package fx0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b[] f233977d;

    static {
        b[] bVarArr = {new b("PlayableEnd", 0, 0), new b("PlayableFirstFrame", 1, 1), new b("PlayableError", 2, 2), new b("PlayableCustomEvent", 3, 3)};
        f233977d = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f233977d.clone();
    }
}
