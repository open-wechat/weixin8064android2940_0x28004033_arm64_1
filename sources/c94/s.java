package c94;

import f74.j3;
import gf5.qu;
import gf5.uu;
import java.util.Map;

/* loaded from: classes9.dex */
public final class s extends j3 {

    /* renamed from: f, reason: collision with root package name */
    public static final r f21088f = new r(null);

    public s() {
        super(null, 1, null);
    }

    public final void g0(Map map) {
        Map map2;
        if (map == null || (map2 = this.f226767e) == null) {
            return;
        }
        map2.putAll(map);
    }

    public final void j0(qu bizType) {
        kotlin.jvm.internal.o.g(bizType, "bizType");
        uu uuVar = this.f368716d;
        uuVar.f245125e = bizType;
        uuVar.f245128h[2] = true;
    }

    public final void o0(String routerName) {
        kotlin.jvm.internal.o.g(routerName, "routerName");
        uu uuVar = this.f368716d;
        uuVar.f245126f = routerName;
        uuVar.f245128h[3] = true;
    }
}
