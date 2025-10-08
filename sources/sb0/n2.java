package sb0;

import android.content.Context;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import wq4.kq2;

@cv4.b
/* loaded from: classes9.dex */
public final class n2 extends bv4.w implements mh4.a1 {

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f354349d = new ConcurrentHashMap();

    public final void aa(mh4.b2 routeItem) {
        com.tencent.mm.protobuf.g byteString;
        kotlin.jvm.internal.o.g(routeItem, "routeItem");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("preloadParams", routeItem.f305022d);
        ra raVarI0 = ((w6) ((f5) bv4.n0.c(f5.class))).ke().I0("Search.Entrance");
        if (raVarI0 != null) {
            JSONObject jSONObject2 = new JSONObject();
            String str = raVarI0.field_tipsId;
            if (str == null) {
                str = "";
            }
            jSONObject2.putOpt("redPointMsgId", str);
            kq2 kq2VarK0 = raVarI0.K0();
            String strI = (kq2VarK0 == null || (byteString = kq2VarK0.getByteString(4)) == null) ? null : byteString.i();
            jSONObject2.putOpt("byPassInfo", strI != null ? strI : "");
            String string = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            jSONObject.putOpt("reddotParams", string);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchLiteAppJsApiFeatureService", "did dispatch page info: " + jSONObject, null);
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        if (g0Var != null) {
            ((com.tencent.mm.feature.lite.i) g0Var).lb(routeItem.f305019a, "preloadSearchTeachData", jSONObject);
        }
    }

    public void da(int i16, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        mh4.b2 b2VarMa = ma(i16);
        if (b2VarMa == null) {
            return;
        }
        if (!b2VarMa.b(false)) {
            int i17 = t3.f179156a;
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_discover_page_preload_search_webview, 0) == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchLiteAppJsApiFeatureService", "try preload wearch webView for scene: " + i16, null);
                if (i16 == 123) {
                    ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
                    if (mh4.l2.h(false) != 0) {
                        mh4.l2.p(0L, false, true, 1);
                        return;
                    }
                }
                mh4.l2.o();
                return;
            }
            return;
        }
        boolean z16 = b2VarMa.f305023e;
        String str2 = b2VarMa.f305019a;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchLiteAppJsApiFeatureService", "not preload liteApp for config, " + i16 + " appid: " + str2, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchLiteAppJsApiFeatureService", "try preload liteapp for scene " + i16 + " appid: " + str2, null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = str2;
        if (((i40.g0) bv4.n0.c(i40.g0.class)) == null) {
            return;
        }
        ga(i16);
        if (com.tencent.mm.plugin.lite.logic.z0.r().y((String) h0Var.f292782d) != null) {
            fa(context, (String) h0Var.f292782d, b2VarMa);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchLiteAppJsApiFeatureService", "checkLiteApp, liteAppId: " + ((String) h0Var.f292782d), null);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ia((String) h0Var.f292782d, new i2(this, context, h0Var, b2VarMa));
    }

    public final void fa(Context context, String str, mh4.b2 b2Var) {
        ConcurrentHashMap concurrentHashMap = f354349d;
        de5.c cVar = (de5.c) concurrentHashMap.get(b2Var.a());
        if (cVar != null) {
            cVar.cancel(false);
        }
        concurrentHashMap.remove(b2Var.a());
        rd5.u0 u0Var = rd5.t0.f344539d;
        j2 j2Var = new j2(str, b2Var, context);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(j2Var, 500L, false);
    }

    public void ga(int i16) throws JSONException {
        mh4.b2 b2VarMa = ma(i16);
        if (b2VarMa == null) {
            return;
        }
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        boolean z16 = false;
        if (g0Var != null && ((com.tencent.mm.feature.lite.i) g0Var).we(b2VarMa.f305019a)) {
            z16 = true;
        }
        if (z16) {
            aa(b2VarMa);
            return;
        }
        i40.g0 g0Var2 = (i40.g0) bv4.n0.c(i40.g0.class);
        if (g0Var2 != null) {
            ((com.tencent.mm.feature.lite.i) g0Var2).hb(b2VarMa.f305019a, 300, true, 10L, new k2(b2VarMa, this));
        }
    }

    public final mh4.b2 ma(int i16) throws JSONException {
        String strOptString;
        if (((tb0.v0) bv4.n0.c(tb0.v0.class)) == null) {
            return null;
        }
        HashMap map = mh4.i2.f305174a;
        ((a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).getClass();
        JSONObject jSONObjectD = mh4.i2.d("exptConfig");
        if (!jSONObjectD.isNull("items") && (strOptString = jSONObjectD.optString("items")) != null) {
            try {
                JSONArray jSONArray = new JSONArray(strOptString);
                for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i17);
                    if (jSONObject != null && jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) == i16) {
                        String string = jSONObject.getString("exptKey");
                        String string2 = jSONObject.getString("appId");
                        String string3 = jSONObject.getString(WxaLiteAppInfo.KEY_PAGE);
                        if (string2 == null || string3 == null) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebSearch.WebSearchConfigLogic", "can not find route item for scene %d", Integer.valueOf(i16));
                            return null;
                        }
                        mh4.b2 b2Var = new mh4.b2(i16, string2, string3);
                        b2Var.f305021c = string;
                        b2Var.f305023e = jSONObject.optInt("preloadLiteApp") > 0;
                        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                        b2Var.f305022d = jSONObject.optString("preloadParams");
                        kotlin.jvm.internal.o.g(jSONObject.optString("query"), "<set-?>");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchConfigLogic", "get search route info scene: %d, appid: %s, exptKey: %s, page: %s, preloadLiteApp: %b", Integer.valueOf(i16), string2, string, string3, Boolean.valueOf(b2Var.f305023e));
                        return b2Var;
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.WebSearchConfigLogic", e16, "failed get search route item for params %s", strOptString);
                return null;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebSearch.WebSearchConfigLogic", "no config route item for scene %d", Integer.valueOf(i16));
        return null;
    }
}
