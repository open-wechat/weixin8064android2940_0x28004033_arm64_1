package wk5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ v[] f393313d;

    static {
        v[] vVarArr = {new v("IGNORE_CASE", 0, 2, 0, 2, null), new v("MULTILINE", 1, 8, 0, 2, null), new v("LITERAL", 2, 16, 0, 2, null), new v("UNIX_LINES", 3, 1, 0, 2, null), new v("COMMENTS", 4, 4, 0, 2, null), new v("DOT_MATCHES_ALL", 5, 32, 0, 2, null), new v("CANON_EQ", 6, 128, 0, 2, null)};
        f393313d = vVarArr;
        wh5.b.a(vVarArr);
    }

    public v(String str, int i16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f393313d.clone();
    }
}
