package xh4;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.net.URLDecoder;
import kotlin.Metadata;
import mh4.i1;
import mh4.l1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.t20;
import wq4.wx6;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lxh4/i;", "Lcom/tencent/mm/plugin/lite/api/p;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class i extends com.tencent.mm.plugin.lite.api.p implements u0 {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("MicroMsg.LiteAppJsApiGetSearchSuggestionData", jSONObject != null ? jSONObject.toString() : null, null);
        if (jSONObject != null) {
            l1 l1Var = new l1();
            try {
                l1Var.f305195b = URLDecoder.decode(jSONObject.optString("query", ""), rv.f32703b);
            } catch (Exception unused) {
            }
            l1Var.f305218y = jSONObject.optString("requestId");
            l1Var.f305197d = jSONObject.optInt("type", 0);
            l1Var.f305199f = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            l1Var.f305194a = jSONObject.optInt("isHomePage", 0);
            l1Var.f305210q = hashCode();
            l1Var.H = jSONObject.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION, 0);
            String strOptString = jSONObject.optString("prefixQuery", "");
            String str2 = true ^ (strOptString == null || strOptString.length() == 0) ? strOptString : null;
            if (str2 != null) {
                l1Var.f305205l.add(str2);
            }
            int iOptInt = jSONObject.optInt("requestType", 0);
            String strOptString2 = jSONObject.optString("extReqParams", "");
            kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
            if (!x8.K0(strOptString2)) {
                try {
                    JSONArray jSONArray = new JSONArray(strOptString2);
                    int length = jSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i16);
                        t20 t20Var = new t20();
                        t20Var.f410410d = jSONObject2.optString("key", "");
                        t20Var.f410411e = jSONObject2.optInt("uintValue", 0);
                        t20Var.f410412f = jSONObject2.optString("textValue", "");
                        l1Var.f305208o.add(t20Var);
                    }
                } catch (Exception unused2) {
                }
            }
            jSONObject.optInt("subtype", 0);
            if (iOptInt != 0) {
                return;
            }
            i1 i1Var = new i1(l1Var);
            j1.d().a(1161, this);
            j1.d().g(i1Var);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        if (n1Var instanceof i1) {
            i1 i1Var = (i1) n1Var;
            if (i1Var.f305173h.f305210q == hashCode()) {
                s1 s1VarD = j1.d();
                i1Var.getClass();
                s1VarD.s(1161, this);
                if (i16 != 0 || i17 != 0) {
                    this.f134947f.a("netScene fail");
                    m2.s("MicroMsg.LiteAppJsApiGetSearchSuggestionData", "NetSceneMMWebSuggest fail, " + i17 + ", " + i16 + ", " + str, null);
                    return;
                }
                wx6 wx6Var = i1Var.f305172g;
                if (wx6Var != null) {
                    String str2 = wx6Var.f413832f;
                    if (str2 == null) {
                        str2 = "{}";
                    }
                    JSONObject jSONObject = new JSONObject(str2);
                    jSONObject.put("requestID", i1Var.f305173h.f305218y);
                    JSONObject jSONObjectPut = new JSONObject().put("json", jSONObject.toString()).put("jsonRefer", 2);
                    m2.j("MicroMsg.LiteAppJsApiGetSearchSuggestionData", "callback " + jSONObjectPut, null);
                    this.f134947f.d(jSONObjectPut, false);
                }
            }
        }
    }
}
