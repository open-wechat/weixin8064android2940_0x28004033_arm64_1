package d51;

import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d extends n0 {
    private static final int CTRL_INDEX = 1505;
    public static final String NAME = "onGetSmiley";

    public final void x(String emoticonText, t8 service) {
        o.g(emoticonText, "emoticonText");
        o.g(service, "service");
        if (service.isRunning()) {
            HashMap map = new HashMap(2);
            map.put("errMsg", "ok");
            map.put("smiley", emoticonText);
            t(map);
            u(service);
            m();
        }
    }
}
