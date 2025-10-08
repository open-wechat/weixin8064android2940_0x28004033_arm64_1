package gt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f255631d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f255632e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f255633f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f255634g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f255635h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f255636i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ g[] f255637m;

    static {
        g gVar = new g("Success", 0);
        f255631d = gVar;
        g gVar2 = new g("Error", 1);
        g gVar3 = new g("InvalidMsgError", 2);
        f255632e = gVar3;
        g gVar4 = new g("RevokeMsgError", 3);
        f255633f = gVar4;
        g gVar5 = new g("FlowApiError", 4);
        f255634g = gVar5;
        g gVar6 = new g("XmlError", 5);
        g gVar7 = new g("DownloadError", 6);
        f255635h = gVar7;
        g gVar8 = new g("UploadError", 7);
        f255636i = gVar8;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8};
        f255637m = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f255637m.clone();
    }
}
