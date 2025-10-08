package xh4;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import mh4.i2;
import mh4.t1;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import sb0.a2;
import tb0.v0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lxh4/j;", "Lcom/tencent/mm/plugin/lite/api/p;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class j extends com.tencent.mm.plugin.lite.api.p implements u0 {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        f0 f0Var;
        if (jSONObject != null) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            kotlin.jvm.internal.o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                kotlin.jvm.internal.o.d(next);
                map.put(next, jSONObject.opt(next));
            }
            m2.j("MicroMsg.LiteAppJsApiGetTeachSearchData", "[getTeachSearchData] params: %s", map);
            int iD = o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            int iD2 = o1.d(map, "type", 0);
            String str2 = (String) map.get("requestId");
            String str3 = (String) map.get("guideInfo");
            String str4 = (String) map.get("sessionId");
            Object obj = map.get("h5Version");
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue == 0) {
                iIntValue = o1.a(9);
            }
            String strF = k2.f(a3.f181960a);
            ((a2) ((v0) n0.c(v0.class))).getClass();
            t1 t1Var = new t1(iD, iD2, iIntValue, hashCode(), strF, i2.d("discoverSearchEntry").optLong("guideParam"), str2, str4, str3, null);
            j1.d().a(1048, this);
            j1.d().g(t1Var);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f134947f.a("data is nil");
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        if (n1Var instanceof t1) {
            t1 t1Var = (t1) n1Var;
            int i18 = t1Var.f305297i;
            m2.j("MicroMsg.LiteAppJsApiGetTeachSearchData", "onSceneEnd errType = " + i16 + ", errCode = " + i17 + ", webviewID = " + i18, null);
            if (i18 == hashCode()) {
                j1.d().s(1048, this);
                if (i16 == 0 && i17 == 0) {
                    y(0, t1Var.f305294f.f396209d, 0, t1Var.f305298m);
                } else {
                    y(0, "", 0, t1Var.f305298m);
                }
            }
        }
    }

    public final void y(int i16, String str, int i17, String str2) throws JSONException {
        m2.j("MicroMsg.LiteAppJsApiGetTeachSearchData", "onTeachSearchDataReady", null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestType", i16);
        jSONObject.put("json", str);
        jSONObject.put("isCacheData", i17);
        jSONObject.put("requestId", str2);
        this.f134947f.d(jSONObject, false);
    }
}
