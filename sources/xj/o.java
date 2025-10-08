package xj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: e, reason: collision with root package name */
    public static final n f424060e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f424061f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o[] f424062g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f424063h;

    /* renamed from: d, reason: collision with root package name */
    public final String f424064d;

    static {
        o oVar = new o("OPEN_IMAGE_STR", 0, "openImage");
        f424061f = oVar;
        o[] oVarArr = {oVar, new o("OPEN_MP_PUBLISH_STR", 1, "openMpPublish"), new o("OPEN_MP_ARTICLE_STR", 2, "openMpArticle"), new o("OPEN_REGISTER_PAGE_STR", 3, "openRegisterPage"), new o("OPEN_WEAPP_STR", 4, "openWeApp")};
        f424062g = oVarArr;
        f424063h = wh5.b.a(oVarArr);
        f424060e = new n(null);
    }

    public o(String str, int i16, String str2) {
        this.f424064d = str2;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f424062g.clone();
    }
}
