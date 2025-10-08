package sh0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f356094d;

    static {
        a[] aVarArr = {new a("CDN_QUALITY_HD", 0, 0), new a("CDN_QUALITY_SD1", 1, 1), new a("CDN_QUALITY_SD2", 2, 2), new a("CDN_QUALITY_SM", 3, 3), new a("CDN_QUALITY_SB", 4, 4), new a("CDN_QUALITY_HEVC", 5, 5), new a("CDN_QUALITY_AUTO_CLIQOS", 6, 101), new a("CDN_QUALITY_AUTO_SVRML", 7, 102)};
        f356094d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f356094d.clone();
    }
}
