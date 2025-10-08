package y42;

/* loaded from: classes2.dex */
public abstract class p extends k0 {

    /* renamed from: f, reason: collision with root package name */
    public final lf0.g f429664f;

    /* renamed from: g, reason: collision with root package name */
    public String f429665g;

    /* renamed from: h, reason: collision with root package name */
    public String f429666h;

    /* renamed from: i, reason: collision with root package name */
    public final long f429667i;

    /* renamed from: j, reason: collision with root package name */
    public final String f429668j;

    /* renamed from: k, reason: collision with root package name */
    public long f429669k;

    public p(lf0.g data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f429664f = data;
        this.f429665g = data.optString("url");
        this.f429666h = "";
        this.f429668j = "";
        String strOptString = data.optString("uxinfo");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f429666h = strOptString;
        this.f429667i = data.optLong("aid");
        String strOptString2 = data.optString("ad_posid");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        this.f429668j = strOptString2;
        this.f429669k = ah0.v.Y(data.optString("canvas_id"));
    }
}
