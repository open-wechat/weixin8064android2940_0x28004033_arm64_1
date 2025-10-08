package gd1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b0[] f237532d;

    static {
        b0[] b0VarArr = {new b0("SUCCESS", 0, 0), new b0("CACHED_COMPLETE", 1, 1), new b0("CANCEL_BY_PLAYING", 2, 2), new b0("MEDIA_IS_DOWNLOADING", 3, -21006)};
        f237532d = b0VarArr;
        wh5.b.a(b0VarArr);
    }

    public b0(String str, int i16, int i17) {
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) f237532d.clone();
    }
}
