package id0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b[] f269278d;

    static {
        b[] bVarArr = {new b("Image", 0), new b("Video", 1)};
        f269278d = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f269278d.clone();
    }
}
