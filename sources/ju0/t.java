package ju0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f284265d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f284266e;

    /* renamed from: f, reason: collision with root package name */
    public static final t f284267f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ t[] f284268g;

    static {
        t tVar = new t("UnKnown", 0, 0);
        f284265d = tVar;
        t tVar2 = new t("DownloadOriginVideo", 1, 1);
        f284266e = tVar2;
        t tVar3 = new t("DownloadThumbVideo", 2, 2);
        f284267f = tVar3;
        t[] tVarArr = {tVar, tVar2, tVar3};
        f284268g = tVarArr;
        wh5.b.a(tVarArr);
    }

    public t(String str, int i16, int i17) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f284268g.clone();
    }
}
