package x61;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class b extends com.tencent.mm.plugin.appbrand.jsapi.n0 {
    private static final int CTRL_INDEX = -1;
    private static final String NAME = "onNetworkWeakChange";

    public static void x(com.tencent.mm.plugin.appbrand.jsapi.l lVar, boolean z16) {
        HashMap map = new HashMap();
        String str = z.E(a3.f181960a).f421008d;
        map.put("networkType", str);
        map.put("weakNet", Boolean.valueOf(z16));
        m2.j("MicroMsg.AppBrandOnNetworkWeakChangeEvent", "networkType = %s,weakNet = %b", str, Boolean.valueOf(z16));
        b bVar = new b();
        bVar.u(lVar);
        bVar.t(map);
        bVar.m();
    }
}
