package sx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import org.json.JSONArray;
import org.json.JSONObject;
import wk5.n0;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f359495a = new b();

    public final void a(JSONArray childsJson, List childsList, xx3.c node, int i16, int i17, Map map) {
        SnsMethodCalculate.markStartTimeMs("reserveTree", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.JsDataMapper");
        o.g(childsJson, "childsJson");
        o.g(childsList, "childsList");
        o.g(node, "node");
        int length = childsJson.length();
        for (int i18 = 0; i18 < length; i18++) {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObjectOptJSONObject = childsJson.optJSONObject(i18);
            String strOptString = jSONObjectOptJSONObject.optString("k");
            String str = "";
            if (strOptString == null) {
                strOptString = "";
            }
            String strOptString2 = jSONObjectOptJSONObject.optString(BaseSwitches.V);
            o.d(strOptString2);
            if (!n0.K(strOptString2) || (map != null && (strOptString2 = (String) map.get(strOptString)) != null)) {
                str = strOptString2;
            }
            xx3.c cVar = new xx3.c(strOptString, str, arrayList, node);
            childsList.add(cVar);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("childs");
            if (jSONArrayOptJSONArray != null && i16 < i17) {
                f359495a.a(jSONArrayOptJSONArray, arrayList, cVar, i16 + 1, i17, map);
            }
        }
        SnsMethodCalculate.markEndTimeMs("reserveTree", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.JsDataMapper");
    }
}
