package xh4;

import android.text.TextUtils;
import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.URLDecoder;
import java.util.LinkedList;
import kotlin.Metadata;
import mh4.f1;
import mh4.l1;
import mh4.q1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.ej6;
import wq4.ql4;
import wq4.r27;
import wq4.t20;
import wq4.v66;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lxh4/h;", "Lcom/tencent/mm/plugin/lite/api/p;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class h extends com.tencent.mm.plugin.lite.api.p implements u0 {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("MicroMsg.LiteAppJsApiGetSearchData", jSONObject != null ? jSONObject.toString() : null, null);
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            l1 l1Var = new l1();
            LinkedList linkedList = l1Var.f305208o;
            l1Var.f305195b = jSONObject.optString("query");
            l1Var.f305196c = jSONObject.optInt("offset", 0);
            l1Var.f305197d = jSONObject.optInt("type", 0);
            l1Var.f305199f = iOptInt;
            l1Var.f305202i = jSONObject.optString("sugId");
            l1Var.f305204k = jSONObject.optInt("sugType", 0);
            l1Var.f305203j = jSONObject.optString("prefixSug");
            l1Var.f305217x = jSONObject.optString("poiInfo");
            l1Var.H = jSONObject.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION, 0);
            l1Var.f305194a = jSONObject.optBoolean("isHomePage", false) ? 1 : 0;
            l1Var.f305200g = jSONObject.optString("searchId");
            if (jSONObject.has("sessionId")) {
                l1Var.f305215v = jSONObject.optString("sessionId");
            }
            l1Var.f305201h = jSONObject.optInt("sceneActionType", 1);
            jSONObject.optInt("displayPattern", 2);
            l1Var.f305206m = jSONObject.optInt("sugPosition", 0);
            jSONObject.optString("sugBuffer");
            l1Var.f305218y = jSONObject.optString("requestId");
            l1Var.f305215v = jSONObject.optString("sessionId");
            l1Var.f305216w = jSONObject.optString("subSessionId");
            jSONObject.optString("tagId");
            l1Var.D = jSONObject.optBoolean("fromTagSearch", false);
            try {
                JSONObject jSONObject2 = new JSONObject(URLDecoder.decode(jSONObject.optString("extClientParams"), ProtocolPackage.ServerEncoding));
                l1Var.F = jSONObject2.optString("ShareSceneId");
                l1Var.G = jSONObject2.optInt("SnsContentType");
                String strOptString = jSONObject2.optString("exposedFingerWord");
                String strOptString2 = jSONObject2.optString("matchedFingerWord");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    t20 t20Var = new t20();
                    t20Var.f410410d = "exposedFingerWord";
                    t20Var.f410412f = strOptString;
                    t20 t20Var2 = new t20();
                    t20Var2.f410410d = "matchedFingerWord";
                    t20Var2.f410412f = strOptString2;
                    linkedList.add(t20Var);
                    linkedList.add(t20Var2);
                }
            } catch (Throwable unused) {
            }
            String strOptString3 = jSONObject.optString("extReqParams");
            if (!x8.K0(strOptString3)) {
                try {
                    JSONArray jSONArray = new JSONArray(strOptString3);
                    int length = jSONArray.length();
                    int i16 = 0;
                    while (i16 < length) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i16);
                        t20 t20Var3 = new t20();
                        t20Var3.f410410d = jSONObject3.optString("key", "");
                        int i17 = length;
                        t20Var3.f410411e = jSONObject3.optInt("uintValue", 0);
                        t20Var3.f410412f = jSONObject3.optString("textValue", "");
                        linkedList.add(t20Var3);
                        i16++;
                        length = i17;
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.LiteAppJsApiGetSearchData", e16, "commKvJSONArray", new Object[0]);
                }
            }
            String strOptString4 = jSONObject.optString("matchUser");
            if (!x8.K0(strOptString4)) {
                try {
                    JSONObject jSONObject4 = new JSONObject(strOptString4);
                    ej6 ej6Var = new ej6();
                    ej6Var.f398238d = jSONObject4.optString("userName");
                    ej6Var.f398239e = jSONObject4.optString("matchWord");
                    if (!TextUtils.isEmpty(ej6Var.f398238d)) {
                        l1Var.f305198e.add(ej6Var);
                    }
                } catch (Exception e17) {
                    m2.n("MicroMsg.LiteAppJsApiGetSearchData", e17, "matchUserJSONArray", new Object[0]);
                }
            }
            String strOptString5 = jSONObject.optString("prefixQuery");
            if (!x8.K0(strOptString5)) {
                try {
                    JSONArray jSONArray2 = new JSONArray(strOptString5);
                    int length2 = jSONArray2.length();
                    for (int i18 = 0; i18 < length2; i18++) {
                        l1Var.f305205l.add(jSONArray2.getString(i18));
                    }
                } catch (Exception e18) {
                    m2.n("MicroMsg.LiteAppJsApiGetSearchData", e18, "prefixQueryJSONArray", new Object[0]);
                }
            }
            String strOptString6 = jSONObject.optString("tagInfo");
            if (!x8.K0(strOptString6)) {
                try {
                    JSONObject jSONObject5 = new JSONObject(strOptString6);
                    v66 v66Var = new v66();
                    l1Var.f305207n = v66Var;
                    v66Var.f412309e = jSONObject5.optString("tagText");
                    l1Var.f305207n.f412308d = jSONObject5.optInt("tagType");
                    l1Var.f305207n.f412310f = jSONObject5.optString("tagExtValue");
                } catch (Exception e19) {
                    m2.n("MicroMsg.LiteAppJsApiGetSearchData", e19, "tagInfoObj", new Object[0]);
                }
            }
            String strOptString7 = jSONObject.optString("numConditions");
            if (!x8.K0(strOptString7)) {
                try {
                    JSONArray jSONArray3 = new JSONArray(strOptString7);
                    int length3 = jSONArray3.length();
                    for (int i19 = 0; i19 < length3; i19++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray3.optJSONObject(i19);
                        ql4 ql4Var = new ql4();
                        ql4Var.f408382e = jSONObjectOptJSONObject.optLong("from");
                        ql4Var.f408383f = jSONObjectOptJSONObject.optLong("to");
                        ql4Var.f408381d = jSONObjectOptJSONObject.optInt("field");
                        l1Var.f305209p.add(ql4Var);
                    }
                } catch (Exception e26) {
                    m2.n("MicroMsg.LiteAppJsApiGetSearchData", e26, "numConditionsArray", new Object[0]);
                }
            }
            l1Var.f305210q = hashCode();
            l1Var.f305211r = k2.f(a3.f181960a);
            jSONObject.optInt("subType", 0);
            l1Var.f305212s = jSONObject.optInt("isWeAppMore", 0);
            int iOptInt2 = jSONObject.optInt("h5Version", 0);
            if (l1Var.f305212s == 1) {
                r27 r27Var = new r27();
                l1Var.f305213t = r27Var;
                if (iOptInt2 == 0) {
                    r27Var.f408670d = o1.a(3);
                } else {
                    r27Var.f408670d = iOptInt2;
                }
                r27 r27Var2 = l1Var.f305213t;
                r27Var2.f408673g = vt0.l.f385984a;
                r27Var2.f408671e = jSONObject.optInt("subType", 0);
                r27 r27Var3 = l1Var.f305213t;
                r27Var3.f408672f = null;
                r27Var3.f408675i = l1Var.f305206m;
                Object objM = j1.u().d().m(y2.USERINFO_WXA_SEARCH_INPUT_HINT_CONTENT_ID_STRING_SYNC, null);
                if (objM != null && (objM instanceof String)) {
                    l1Var.f305213t.f408674h = (String) objM;
                }
            }
            String strOptString8 = jSONObject.optString("specialSearch");
            if (!x8.K0(strOptString8)) {
                try {
                    JSONObject jSONObject6 = new JSONObject(strOptString8);
                    l1Var.A = jSONObject6.optInt("type", 0);
                    l1Var.B = jSONObject6.optJSONObject("params").optString("reqKey");
                } catch (Exception unused2) {
                }
            }
            mh4.a f1Var = l1Var.A == 2 ? new f1(l1Var) : new q1(l1Var);
            f1Var.f305002d = l1Var.f305210q;
            j1.d().g(f1Var);
            j1.d().a(f1Var.getType(), this);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        if (n1Var instanceof mh4.a) {
            mh4.a aVar = (mh4.a) n1Var;
            if (aVar.f305002d == hashCode()) {
                j1.d().s(aVar.getType(), this);
                if (i16 != 0 || i17 != 0) {
                    m2.s("MicroMsg.LiteAppJsApiGetSearchData", "net scene fail %s", aVar.f305003e);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ret", -1);
                    } catch (JSONException unused) {
                    }
                    String string = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    y(string, aVar);
                    return;
                }
                String strK = aVar.K();
                if (strK == null) {
                    strK = "{}";
                }
                int iL = aVar.L();
                y(strK, aVar);
                if (iL > 0) {
                    m2.j("MicroMsg.LiteAppJsApiGetSearchData", "updateCode %d, need update", Integer.valueOf(iL));
                    ((qw.a) ((rw.r) n0.c(rw.r.class))).aa(27);
                }
            }
        }
    }

    public final void y(String data, mh4.a scene) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(scene, "scene");
        JSONObject jSONObjectPut = new JSONObject().put("json", data).put("requestId", scene.f305005g).put("newQuery", scene.f305004f == 0).put("isNewSearch", scene.f305004f == 0);
        m2.j("MicroMsg.LiteAppJsApiGetSearchData", "callback " + jSONObjectPut, null);
        this.f134947f.d(jSONObjectPut, false);
    }
}
