package p70;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f325554d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e[] f325555e;

    static {
        e eVar = new e("UNKNOWN", 0);
        f325554d = eVar;
        e[] eVarArr = {eVar, new e("CHAT_KEFU_TOOLBAR", 1)};
        f325555e = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f325555e.clone();
    }
}
