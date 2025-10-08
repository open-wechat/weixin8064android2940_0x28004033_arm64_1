package x61;

import java.util.Map;

/* loaded from: classes8.dex */
public final class m extends j {

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f420952c;

    static {
        new l(null);
        f420952c = oh5.h.a(k.f420949d);
    }

    @Override // x61.j, x61.g
    /* renamed from: b */
    public Map a(String type, com.tencent.mm.plugin.appbrand.y component) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(component, "component");
        oh5.g gVar = f420952c;
        ((v1) ((oh5.n) gVar).getValue()).getClass();
        Map mapA = kotlin.jvm.internal.o.b("windowInfo", type) ? ((v1) ((oh5.n) gVar).getValue()).a(type, component) : null;
        return mapA == null ? super.a(type, component) : mapA;
    }
}
