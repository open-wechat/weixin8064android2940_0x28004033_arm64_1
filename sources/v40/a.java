package v40;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f378199d;

    static {
        a[] aVarArr = {new a("IMAGE", 0, 1), new a("VIDEO", 1, 2), new a("FILE", 2, 3), new a("IMAGE_MID_OR_THUMB", 3, 4), new a("VIDEO_THUMB", 4, 5)};
        f378199d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f378199d.clone();
    }
}
