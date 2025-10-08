package id;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import x61.j;

/* loaded from: classes8.dex */
public final class c extends j {

    /* renamed from: c, reason: collision with root package name */
    public static final g f269272c;

    static {
        new b(null);
        f269272c = h.a(a.f269271d);
    }

    @Override // x61.j
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Map a(String type, x component) {
        o.g(type, "type");
        o.g(component, "component");
        g gVar = f269272c;
        ((d) ((n) gVar).getValue()).getClass();
        Map mapA = o.b("windowInfo", type) ? ((d) ((n) gVar).getValue()).a(type, component) : null;
        return mapA == null ? super.a(type, component) : mapA;
    }
}
