package id;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.plugin.appbrand.y;
import java.util.Map;
import kotlin.jvm.internal.o;
import x61.u1;

/* loaded from: classes8.dex */
public final class d extends u1 {
    @Override // x61.u1
    public void c(y yVar, Map outRes) {
        x component = (x) yVar;
        o.g(component, "component");
        o.g(outRes, "outRes");
        int iA = od.b.a(component);
        if (iA > 0) {
            outRes.put("statusBarHeight", Integer.valueOf(iA));
        }
    }
}
