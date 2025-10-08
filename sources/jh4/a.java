package jh4;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f280075a;

    /* renamed from: b, reason: collision with root package name */
    public final b f280076b;

    /* renamed from: c, reason: collision with root package name */
    public final String f280077c;

    public a(String name, b context) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(context, "context");
        this.f280075a = name;
        this.f280076b = context;
        this.f280077c = "MicroMsg.JSAPI." + getClass().getSimpleName() + ':' + context.getClass().getSimpleName();
    }

    public final void a(com.tencent.mm.plugin.appbrand.jsruntime.t jsRuntime) {
        kotlin.jvm.internal.o.g(jsRuntime, "jsRuntime");
        jsRuntime.addJavascriptInterface(this, this.f280075a);
    }
}
