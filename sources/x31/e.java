package x31;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.wexnet.v;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import ph5.b1;

/* loaded from: classes4.dex */
public final class e extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1356;
    public static final String NAME = "getNpuLibsPath";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        if (lVar != null) {
            Map mapD = b1.d(new oh5.l(ConstantsKinda.INTENT_LITEAPP_PATH, v.f201001a.c()));
            String str = z.f182616a;
            if (!(mapD instanceof HashMap)) {
                mapD = new HashMap(mapD);
            }
            mapD.put("errno", 0);
            lVar.a(i16, t("ok", mapD));
        }
    }
}
