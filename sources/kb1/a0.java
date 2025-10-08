package kb1;

/* loaded from: classes8.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.y f288037a;

    /* renamed from: b, reason: collision with root package name */
    public final String f288038b;

    /* renamed from: c, reason: collision with root package name */
    public final String f288039c;

    /* renamed from: d, reason: collision with root package name */
    public final int f288040d;

    public a0(com.tencent.mm.plugin.appbrand.y env, String api, String str, String str2, int i16) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(api, "api");
        this.f288037a = env;
        this.f288038b = api;
        this.f288039c = str2;
        this.f288040d = i16;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("JsAuthExecuteContext(appId='");
        sb6.append(this.f288037a.getAppId());
        sb6.append("', api='");
        sb6.append(this.f288038b);
        sb6.append("', privateArgs='");
        String str = this.f288039c;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append("', callbackId=");
        sb6.append(this.f288040d);
        sb6.append(')');
        return sb6.toString();
    }
}
