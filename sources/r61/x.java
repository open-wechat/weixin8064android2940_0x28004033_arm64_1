package r61;

import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final int f342806a;

    /* renamed from: b, reason: collision with root package name */
    public final int f342807b;

    /* renamed from: c, reason: collision with root package name */
    public final String f342808c;

    /* renamed from: d, reason: collision with root package name */
    public final k f342809d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f342810e;

    /* renamed from: f, reason: collision with root package name */
    public final String f342811f;

    /* renamed from: g, reason: collision with root package name */
    public int f342812g;

    public x(int i16, int i17, String content, k priority, com.tencent.mm.plugin.appbrand.y component) {
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(priority, "priority");
        kotlin.jvm.internal.o.g(component, "component");
        this.f342806a = i16;
        this.f342807b = i17;
        this.f342808c = content;
        this.f342809d = priority;
        this.f342810e = new WeakReference(component);
        String appId = component.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        this.f342811f = appId;
    }
}
