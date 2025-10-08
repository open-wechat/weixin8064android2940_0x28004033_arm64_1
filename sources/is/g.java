package is;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f272254d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f272255e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f272256f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f272257g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f272258h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ g[] f272259i;

    static {
        g gVar = new g("Success", 0);
        f272254d = gVar;
        g gVar2 = new g("Cancel", 1);
        f272255e = gVar2;
        g gVar3 = new g("Error", 2);
        f272256f = gVar3;
        g gVar4 = new g("InvalidFileId", 3);
        f272257g = gVar4;
        g gVar5 = new g("NotSupport", 4);
        f272258h = gVar5;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5};
        f272259i = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f272259i.clone();
    }
}
