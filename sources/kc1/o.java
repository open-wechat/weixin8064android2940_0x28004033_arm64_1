package kc1;

import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class o extends n0 {
    private static final int CTRL_INDEX = 1414;
    private static final String NAME = "onTranslateEntryClick";

    public final void x(t8 service, int i16) {
        kotlin.jvm.internal.o.g(service, "service");
        HashMap map = new HashMap(1);
        map.put("action", Integer.valueOf(i16));
        t(map);
        u(service);
        m();
    }
}
