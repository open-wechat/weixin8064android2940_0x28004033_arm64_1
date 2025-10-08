package k61;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.p0;

/* loaded from: classes6.dex */
public final class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1407;
    private static final String NAME = "listenNewPerformanceMetric";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v0, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.tencent.mm.plugin.appbrand.jsapi.j0, k61.f] */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        ?? arrayList;
        JSONArray jSONArrayOptJSONArray;
        t8 t8Var = (t8) lVar;
        m2.j("MicroMsg.JsApiNewPerformanceMetric", "listenNewPerformanceMetric be used", null);
        if (t8Var == null) {
            return;
        }
        ICommLibReader iCommLibReaderZ = t8Var.z();
        if (!x8.y(iCommLibReaderZ != null ? iCommLibReaderZ.Uc("supportListenNewPerformanceMetric") : null, false)) {
            String str = TextUtils.isEmpty(null) ? "fail:jsapi not supported" : null;
            if (str == null) {
                str = "";
            }
            String str2 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 100);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str, jSONObject2));
            return;
        }
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("names")) == null) {
            arrayList = p0.f327427d;
        } else {
            int length = jSONArrayOptJSONArray.length();
            arrayList = new ArrayList(length);
            for (int i17 = 0; i17 < length; i17++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i17));
            }
        }
        if (t8Var.m(i.class) == null) {
            synchronized (t8Var) {
                if (t8Var.m(i.class) == null) {
                    t8Var.o(new i());
                }
            }
        }
        i iVar = (i) t8Var.m(i.class);
        if (iVar == null) {
            String str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i16, u(str3, jSONObject3));
            m2.e("MicroMsg.JsApiNewPerformanceMetric", "can not find instantiated object of NewPerformanceMetricStateManager from the provided AppBrandService instance.", null);
            return;
        }
        m2.j("MicroMsg.AppBrand.NewPerformanceMetricStateManager", "setListenName:" + arrayList, null);
        HashSet hashSet = new HashSet();
        iVar.f286595d = hashSet;
        hashSet.addAll(arrayList);
        HashMap map = new HashMap();
        map.put("cachePerformanceMetric", new JSONArray(iVar.f286596e.toString()));
        String str5 = z.f182616a;
        map.put("errno", 0);
        String strT = t("ok", map);
        m2.j("MicroMsg.JsApiNewPerformanceMetric", "callback ok, content:" + strT, null);
        t8Var.a(i16, strT);
        iVar.f286596e = new JSONArray();
    }
}
