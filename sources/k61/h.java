package k61;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.performance.m;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = -2;
    private static final String NAME = "setAuditsTraceInfo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("data") : null;
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i17 = 0; i17 < length; i17++) {
            String string = jSONArrayOptJSONArray.getString(i17);
            o.f(string, "getString(...)");
            arrayList.add(string);
        }
        boolean zG = m.g(t8Var.getAppId(), arrayList);
        HashMap map = new HashMap();
        map.put("resp", Boolean.valueOf(zG));
        String str = z.f182616a;
        map.put("errno", 0);
        t8Var.a(i16, t("ok", map));
    }
}
