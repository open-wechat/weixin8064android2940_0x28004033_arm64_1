package id;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.y;
import java.util.HashMap;
import java.util.Map;
import x61.f0;

/* loaded from: classes8.dex */
public final class e extends f0 {
    public e() {
        super(new c());
    }

    @Override // x61.f0, x61.c0
    public Map B(l lVar) {
        x xVar = (x) lVar;
        Map mapB = super.B(xVar);
        int iA = od.b.a(xVar);
        if (iA > 0) {
            ((HashMap) mapB).put("statusBarHeight", Integer.valueOf(iA));
        }
        return mapB;
    }

    @Override // x61.f0
    /* renamed from: D */
    public Map B(y yVar) {
        x xVar = (x) yVar;
        Map mapB = super.B(xVar);
        int iA = od.b.a(xVar);
        if (iA > 0) {
            ((HashMap) mapB).put("statusBarHeight", Integer.valueOf(iA));
        }
        return mapB;
    }
}
