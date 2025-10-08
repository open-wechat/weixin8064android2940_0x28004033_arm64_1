package ti4;

import android.text.TextUtils;
import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import java.util.Map;
import mh4.h1;
import mh4.i1;
import mh4.l1;
import mh4.t1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rg0.j1;
import wq4.ej6;
import wq4.ql4;
import wq4.t20;
import wq4.v66;
import wq4.wx6;

/* loaded from: classes9.dex */
public abstract class v extends s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(n uiComponent) {
        super(uiComponent);
        kotlin.jvm.internal.o.g(uiComponent, "uiComponent");
        j1.d().a(719, this);
        j1.d().a(1161, this);
        j1.d().a(1048, this);
    }

    public void e() {
        j1.d().s(2975, this);
        com.tencent.mm.app.x.INSTANCE.p(this);
        dead();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
        b1.ma().remove(this);
        j1.d().s(719, this);
        j1.d().s(1161, this);
        j1.d().s(1048, this);
    }

    public final n f() {
        o oVar = this.f364784d;
        kotlin.jvm.internal.o.e(oVar, "null cannot be cast to non-null type com.tencent.mm.plugin.websearch.webview.IWebSearchQueryUIComponent<T of com.tencent.mm.plugin.websearch.webview.WebSearchQueryData>");
        return (n) oVar;
    }

    public final l1 g(Map params) throws JSONException {
        kotlin.jvm.internal.o.g(params, "params");
        int iD = o1.d(params, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        l1 l1Var = new l1();
        l1Var.f305195b = o1.e(params, "query");
        l1Var.f305196c = o1.d(params, "offset", 0);
        l1Var.f305197d = o1.d(params, "type", 0);
        l1Var.f305199f = iD;
        l1Var.f305202i = o1.e(params, "sugId");
        l1Var.f305204k = o1.d(params, "sugType", 0);
        l1Var.f305203j = o1.e(params, "prefixSug");
        l1Var.f305217x = o1.e(params, "poiInfo");
        l1Var.f305194a = o1.c(params, "isHomePage", false) ? 1 : 0;
        l1Var.f305200g = o1.e(params, "searchId");
        if (params.containsKey("sessionId")) {
            l1Var.f305215v = o1.e(params, "sessionId");
        }
        l1Var.f305201h = o1.d(params, "sceneActionType", 1);
        o1.d(params, "displayPattern", 2);
        l1Var.f305206m = o1.d(params, "sugPosition", 0);
        o1.e(params, "sugBuffer");
        l1Var.f305218y = o1.e(params, "requestId");
        l1Var.f305215v = o1.e(params, "sessionId");
        l1Var.f305216w = o1.e(params, "subSessionId");
        o1.e(params, "tagId");
        l1Var.f305210q = a();
        l1Var.H = o1.d(params, ProviderConstants.API_COLNAME_FEATURE_VERSION, 0);
        String strE = o1.e(params, "extReqParams");
        if (!x8.K0(strE)) {
            try {
                JSONArray jSONArray = new JSONArray(strE);
                int length = jSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    t20 t20Var = new t20();
                    t20Var.f410410d = jSONObject.optString("key", "");
                    t20Var.f410411e = jSONObject.optInt("uintValue", 0);
                    t20Var.f410412f = jSONObject.optString("textValue", "");
                    l1Var.f305208o.add(t20Var);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.WebSearchQueryData", e16, "commKvJSONArray", new Object[0]);
            }
        }
        String strE2 = o1.e(params, "matchUser");
        if (!x8.K0(strE2)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strE2);
                ej6 ej6Var = new ej6();
                ej6Var.f398238d = jSONObject2.optString("userName");
                ej6Var.f398239e = jSONObject2.optString("matchWord");
                if (!TextUtils.isEmpty(ej6Var.f398238d)) {
                    l1Var.f305198e.add(ej6Var);
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.WebSearch.WebSearchQueryData", e17, "matchUserJSONArray", new Object[0]);
            }
        }
        String strE3 = o1.e(params, "prefixQuery");
        if (!x8.K0(strE3)) {
            try {
                JSONArray jSONArray2 = new JSONArray(strE3);
                int length2 = jSONArray2.length();
                for (int i17 = 0; i17 < length2; i17++) {
                    l1Var.f305205l.add(jSONArray2.getString(i17));
                }
            } catch (Exception e18) {
                m2.n("MicroMsg.WebSearch.WebSearchQueryData", e18, "prefixQueryJSONArray", new Object[0]);
            }
        }
        String strE4 = o1.e(params, "tagInfo");
        if (!x8.K0(strE4)) {
            try {
                JSONObject jSONObject3 = new JSONObject(strE4);
                v66 v66Var = new v66();
                l1Var.f305207n = v66Var;
                v66Var.f412309e = jSONObject3.optString("tagText");
                l1Var.f305207n.f412308d = jSONObject3.optInt("tagType");
                l1Var.f305207n.f412310f = jSONObject3.optString("tagExtValue");
            } catch (Exception e19) {
                m2.n("MicroMsg.WebSearch.WebSearchQueryData", e19, "tagInfoObj", new Object[0]);
            }
        }
        String strE5 = o1.e(params, "numConditions");
        if (!x8.K0(strE5)) {
            try {
                JSONArray jSONArray3 = new JSONArray(strE5);
                int length3 = jSONArray3.length();
                for (int i18 = 0; i18 < length3; i18++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray3.optJSONObject(i18);
                    ql4 ql4Var = new ql4();
                    ql4Var.f408382e = jSONObjectOptJSONObject.optLong("from");
                    ql4Var.f408383f = jSONObjectOptJSONObject.optLong("to");
                    ql4Var.f408381d = jSONObjectOptJSONObject.optInt("field");
                    l1Var.f305209p.add(ql4Var);
                }
            } catch (Exception e26) {
                m2.n("MicroMsg.WebSearch.WebSearchQueryData", e26, "numConditionsArray", new Object[0]);
            }
        }
        l1Var.f305211r = k2.f(a3.f181960a);
        o1.d(params, "subType", 0);
        String strE6 = o1.e(params, "specialSearch");
        if (!x8.K0(strE6)) {
            try {
                JSONObject jSONObject4 = new JSONObject(strE6);
                l1Var.A = jSONObject4.optInt("type", 0);
                l1Var.B = jSONObject4.optJSONObject("params").optString("reqKey");
            } catch (Exception unused) {
            }
        }
        return l1Var;
    }

    public void h(String paramsStr) {
        kotlin.jvm.internal.o.g(paramsStr, "paramsStr");
    }

    public List i() {
        return null;
    }

    public final void j(int i16, String str, int i17, String str2) throws JSONException {
        m2.j("MicroMsg.WebSearch.WebSearchQueryData", "onTeachSearchDataReady", null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestType", i16);
        jSONObject.put("json", str);
        jSONObject.put("isCacheData", i17);
        jSONObject.put("requestId", str2);
        ((t0) t0.f344539d).B(new u(this, jSONObject));
    }

    @Override // ti4.a, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        boolean z16;
        super.onSceneEnd(i16, i17, str, n1Var);
        boolean z17 = n1Var instanceof h1;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z17) {
            h1 h1Var = (h1) n1Var;
            if (h1Var.f305161g.f305210q != a()) {
                y yVarC = f().c();
                if (yVarC != null) {
                    l1 l1Var = h1Var.f305161g;
                    z16 = l1Var.f305196c == 0;
                    String requestId = l1Var.f305218y;
                    kotlin.jvm.internal.o.f(requestId, "requestId");
                    yVarC.p(z16, "{\"ret\":-1}", requestId);
                    return;
                }
                return;
            }
            wx6 wx6Var = h1Var.f305160f;
            if (wx6Var != null) {
                y yVarC2 = f().c();
                if (yVarC2 != null) {
                    l1 l1Var2 = h1Var.f305161g;
                    boolean z18 = l1Var2.f305196c == 0;
                    String str2 = wx6Var.f413832f;
                    String str3 = str2 != null ? str2 : "{}";
                    String requestId2 = l1Var2.f305218y;
                    kotlin.jvm.internal.o.f(requestId2, "requestId");
                    yVarC2.p(z18, str3, requestId2);
                } else {
                    f0Var = null;
                }
                if (f0Var != null) {
                    return;
                }
            }
            y yVarC3 = f().c();
            if (yVarC3 != null) {
                l1 l1Var3 = h1Var.f305161g;
                z16 = l1Var3.f305196c == 0;
                String requestId3 = l1Var3.f305218y;
                kotlin.jvm.internal.o.f(requestId3, "requestId");
                yVarC3.p(z16, "{\"ret\":-1}", requestId3);
                return;
            }
            return;
        }
        if (!(n1Var instanceof i1)) {
            if (n1Var instanceof t1) {
                if (i16 == 0 && i17 == 0) {
                    t1 t1Var = (t1) n1Var;
                    j(0, t1Var.f305294f.f396209d, 0, t1Var.f305298m);
                    return;
                } else {
                    m2.e("MicroMsg.WebSearch.WebSearchQueryData", "onSceneEnd errType %d,errCode %d", Integer.valueOf(i16), Integer.valueOf(i17));
                    j(0, "", 0, ((t1) n1Var).f305298m);
                    return;
                }
            }
            return;
        }
        i1 i1Var = (i1) n1Var;
        if (i1Var.f305173h.f305210q == a()) {
            if (i16 != 0 || i17 != 0) {
                y yVarC4 = f().c();
                if (yVarC4 != null) {
                    yVarC4.t("{\"ret\":-1}");
                    return;
                }
                return;
            }
            wx6 wx6Var2 = i1Var.f305172g;
            if (wx6Var2 != null) {
                y yVarC5 = f().c();
                if (yVarC5 != null) {
                    String str4 = wx6Var2.f413832f;
                    yVarC5.t(str4 != null ? str4 : "{}");
                } else {
                    f0Var = null;
                }
                if (f0Var != null) {
                    return;
                }
            }
            y yVarC6 = f().c();
            if (yVarC6 != null) {
                yVarC6.t("{\"ret\":-1}");
            }
        }
    }
}
