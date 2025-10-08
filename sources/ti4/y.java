package ti4;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import bv4.n0;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.api.q6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.feature.emoji.v3;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import mh4.h1;
import mh4.i1;
import mh4.i2;
import mh4.l1;
import mh4.t1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import sb0.a2;
import tb0.v0;
import wq4.t20;

/* loaded from: classes9.dex */
public abstract class y extends t {

    /* renamed from: g */
    public static final w f364845g = new w(null);

    /* renamed from: f */
    public final String f364846f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(n uiComponent) {
        super(uiComponent);
        kotlin.jvm.internal.o.g(uiComponent, "uiComponent");
        this.f364846f = "MicroMsg.WebSearch.TagSearchJSApi";
    }

    @JavascriptInterface
    public final String getMMWebSearchData(String str) {
        v vVarD;
        m2.j(this.f364846f, "getSearchDataMore " + str, null);
        if (str == null) {
            String string = f().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        }
        n nVarO = o();
        if (nVarO != null && (vVarD = nVarO.d()) != null) {
            JSONObject jSONObject = new JSONObject(str);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            kotlin.jvm.internal.o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                kotlin.jvm.internal.o.d(next);
                map.put(next, jSONObject.opt(next));
            }
            j1.d().g(new h1(vVarD.g(map)));
        }
        String string2 = g().toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }

    @JavascriptInterface
    public String getSearchData(String str) {
        v vVarD;
        m2.j(this.f364846f, "getSearchData " + str, null);
        if (str == null) {
            return f().toString();
        }
        n nVarO = o();
        if (nVarO != null && (vVarD = nVarO.d()) != null) {
            vVarD.h(str);
        }
        return g().toString();
    }

    @JavascriptInterface
    public String getSearchSuggestionData(String str) throws JSONException {
        v vVarD;
        m2.j(this.f364846f, "getSearchSuggestionData " + str, null);
        if (str == null) {
            return f().toString();
        }
        n nVarO = o();
        if (nVarO != null && (vVarD = nVarO.d()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                l1 l1Var = new l1();
                try {
                    l1Var.f305195b = URLDecoder.decode(jSONObject.optString("query", ""), rv.f32703b);
                } catch (Exception unused) {
                }
                l1Var.f305197d = jSONObject.optInt("type", 0);
                l1Var.f305199f = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
                l1Var.f305194a = jSONObject.optInt("isHomePage", 0);
                l1Var.f305210q = vVarD.a();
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
                if (iOptInt == 0) {
                    j1.d().g(new i1(l1Var));
                }
            } catch (Exception unused3) {
            }
        }
        return g().toString();
    }

    @JavascriptInterface
    public String getTeachSearchData(String str) {
        v vVarD;
        m2.j(this.f364846f, "getTeachSearchData = %s", str);
        if (str == null) {
            return f().toString();
        }
        n nVarO = o();
        if (nVarO != null && (vVarD = nVarO.d()) != null) {
            JSONObject jSONObject = new JSONObject(str);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            kotlin.jvm.internal.o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                kotlin.jvm.internal.o.d(next);
                map.put(next, jSONObject.opt(next));
            }
            m2.j("MicroMsg.WebSearch.WebSearchQueryData", "RcmGuideSearchWebData, getTeachSearchData: %s", map);
            int iD = o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            int iD2 = o1.d(map, "type", 0);
            String str2 = (String) map.get("requestId");
            String str3 = (String) map.get("guideInfo");
            String str4 = (String) map.get("sessionId");
            String strF = k2.f(a3.f181960a);
            ((a2) ((v0) n0.c(v0.class))).getClass();
            j1.d().g(new t1(iD, iD2, o1.a(9), 0, strF, i2.d("discoverSearchEntry").optLong("guideParam"), str2, str4, str3, vVarD.i()));
        }
        return g().toString();
    }

    public final n o() {
        vh4.c cVar = this.f381850a;
        if (cVar instanceof n) {
            return (n) cVar;
        }
        return null;
    }

    @JavascriptInterface
    public final String openEmojiDesignerPage(String str) {
        String str2 = "";
        String str3 = this.f364846f;
        m2.j(str3, "openEmojiDesignerPage %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optInt("precedingScene", 0);
            jSONObject.optInt("entranceScene", 0);
            boolean zOptBoolean = jSONObject.optBoolean("fromPop", true);
            String strOptString = jSONObject.optString("searchId", "");
            String strOptString2 = jSONObject.optString("docId", "");
            String strOptString3 = jSONObject.optString("designerId", "");
            String strOptString4 = jSONObject.optString("designerName", "");
            String strOptString5 = jSONObject.optString("designerThumbUrl", "");
            int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            vj.v vVar = new vj.v();
            vVar.f383170a = x8.q1(Integer.valueOf(iOptInt));
            vVar.f383029u = zOptBoolean;
            if (strOptString == null) {
                strOptString = "";
            }
            vVar.f383024p = strOptString;
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            vVar.f383025q = strOptString2;
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            vVar.f383015g = strOptString3;
            if (strOptString4 == null) {
                strOptString4 = "";
            }
            vVar.f383017i = strOptString4;
            if (strOptString5 != null) {
                str2 = strOptString5;
            }
            vVar.f383018j = str2;
            vVar.f383171b = true;
            n nVarO = o();
            if (nVarO == null) {
                String string = f().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                return string;
            }
            q6 q6Var = (q6) n0.c(q6.class);
            if (q6Var == null) {
                m2.e(str3, "emoticon page service not found", null);
                String string2 = f().toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                return string2;
            }
            ((v3) q6Var).aa(nVarO.I(), vVar);
            String string3 = g().toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            return string3;
        } catch (Exception e16) {
            m2.n(str3, e16, "openEmojiDesignerPage", new Object[0]);
            String string4 = f().toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            return string4;
        }
    }

    @JavascriptInterface
    public final String openEmojiProductPage(String str) {
        String str2 = this.f364846f;
        m2.j(str2, "openEmojiProductPage %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("productId");
            int iOptInt = jSONObject.optInt("precedingScene", 0);
            int iOptInt2 = jSONObject.optInt("entranceScene", 0);
            boolean zOptBoolean = jSONObject.optBoolean("fromPop", true);
            String strOptString2 = jSONObject.optString("searchId", "");
            String strOptString3 = jSONObject.optString("docId", "");
            jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            kotlin.jvm.internal.o.d(strOptString);
            vj.c0 c0Var = new vj.c0(strOptString);
            c0Var.f383223f = iOptInt;
            c0Var.f383170a = iOptInt2;
            c0Var.f383230m = zOptBoolean;
            kotlin.jvm.internal.o.d(strOptString2);
            c0Var.f383226i = strOptString2;
            kotlin.jvm.internal.o.d(strOptString3);
            c0Var.f383227j = strOptString3;
            n nVarO = o();
            if (nVarO == null) {
                return f().toString();
            }
            p6 p6Var = (p6) n0.c(p6.class);
            if (p6Var == null) {
                m2.e(str2, "emoticon liteapp service not found", null);
                return f().toString();
            }
            ((t3) p6Var).aa(nVarO.I(), c0Var);
            return g().toString();
        } catch (Exception e16) {
            m2.n(str2, e16, "openEmojiProductPage", new Object[0]);
            return f().toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x012a A[Catch: Exception -> 0x0182, TryCatch #3 {Exception -> 0x0182, blocks: (B:64:0x0014, B:72:0x0079, B:73:0x007e, B:77:0x00c1, B:79:0x00ce, B:81:0x00d5, B:83:0x00f0, B:85:0x00f5, B:101:0x0116, B:107:0x0133, B:102:0x011b, B:103:0x0120, B:104:0x0125, B:105:0x012a, B:106:0x012f, B:84:0x00f3), top: B:119:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012f A[Catch: Exception -> 0x0182, TryCatch #3 {Exception -> 0x0182, blocks: (B:64:0x0014, B:72:0x0079, B:73:0x007e, B:77:0x00c1, B:79:0x00ce, B:81:0x00d5, B:83:0x00f0, B:85:0x00f5, B:101:0x0116, B:107:0x0133, B:102:0x011b, B:103:0x0120, B:104:0x0125, B:105:0x012a, B:106:0x012f, B:84:0x00f3), top: B:119:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce A[Catch: Exception -> 0x0182, TryCatch #3 {Exception -> 0x0182, blocks: (B:64:0x0014, B:72:0x0079, B:73:0x007e, B:77:0x00c1, B:79:0x00ce, B:81:0x00d5, B:83:0x00f0, B:85:0x00f5, B:101:0x0116, B:107:0x0133, B:102:0x011b, B:103:0x0120, B:104:0x0125, B:105:0x012a, B:106:0x012f, B:84:0x00f3), top: B:119:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f0 A[Catch: Exception -> 0x0182, TryCatch #3 {Exception -> 0x0182, blocks: (B:64:0x0014, B:72:0x0079, B:73:0x007e, B:77:0x00c1, B:79:0x00ce, B:81:0x00d5, B:83:0x00f0, B:85:0x00f5, B:101:0x0116, B:107:0x0133, B:102:0x011b, B:103:0x0120, B:104:0x0125, B:105:0x012a, B:106:0x012f, B:84:0x00f3), top: B:119:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f3 A[Catch: Exception -> 0x0182, TryCatch #3 {Exception -> 0x0182, blocks: (B:64:0x0014, B:72:0x0079, B:73:0x007e, B:77:0x00c1, B:79:0x00ce, B:81:0x00d5, B:83:0x00f0, B:85:0x00f5, B:101:0x0116, B:107:0x0133, B:102:0x011b, B:103:0x0120, B:104:0x0125, B:105:0x012a, B:106:0x012f, B:84:0x00f3), top: B:119:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fa  */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String openWeAppPage(java.lang.String r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ti4.y.openWeAppPage(java.lang.String):java.lang.String");
    }

    @JavascriptInterface
    public final String openWeAppProfile(String str) {
        String str2 = this.f364846f;
        m2.j(str2, "openWeAppProfile %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("searchId", "");
            String strOptString2 = jSONObject.optString("docId", "");
            int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            int iOptInt2 = jSONObject.optInt("fromScene", 0);
            int iOptInt3 = jSONObject.optInt("type", 0);
            String strOptString3 = jSONObject.optString("weAppUsername", "");
            Bundle bundle = new Bundle();
            bundle.putInt("stat_scene", 8);
            bundle.putString("stat_search_id", strOptString);
            String str3 = strOptString + ':' + strOptString2 + ':' + iOptInt + ':' + iOptInt3;
            Intent intent = new Intent();
            intent.putExtra("key_username", strOptString3);
            intent.putExtra("key_can_swipe_back", true);
            intent.putExtra("key_from_scene", iOptInt2);
            intent.putExtra("key_scene_note", str3);
            intent.putExtra("_stat_obj", bundle);
            n nVarO = o();
            if (nVarO == null) {
                return f().toString();
            }
            oq4.l.j(nVarO.I(), "appbrand", ".ui.AppBrandProfileUI", intent, null);
            return g().toString();
        } catch (Exception e16) {
            m2.n(str2, e16, a71.c.NAME, new Object[0]);
            return f().toString();
        }
    }

    public final void p(boolean z16, String json, String requestId) {
        BaseWebSearchWebView webView;
        kotlin.jvm.internal.o.g(json, "json");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("newQuery", z16);
            jSONObject.put("json", json);
            jSONObject.put("requestId", requestId);
        } catch (Exception unused) {
        }
        vh4.c cVar = this.f381850a;
        if (cVar == null || (webView = cVar.getWebView()) == null) {
            return;
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onMMWebSearchDataReady", string);
            String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onMMWebSearchDataReady", "onMMWebSearchDataReady", string}, 3));
            kotlin.jvm.internal.o.f(str, "format(...)");
            ah0.v.V(new vh4.h0(webView, str));
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
        }
    }

    public final void q(boolean z16, String json, String requestId) throws JSONException {
        BaseWebSearchWebView webView;
        kotlin.jvm.internal.o.g(json, "json");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("newQuery", z16);
            jSONObject.put("json", json);
            jSONObject.put("requestId", requestId);
        } catch (Exception unused) {
        }
        vh4.c cVar = this.f381850a;
        if (cVar == null || (webView = cVar.getWebView()) == null) {
            return;
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onSearchDataReady", string);
            String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onSearchDataReady", "onSearchDataReady", string}, 3));
            kotlin.jvm.internal.o.f(str, "format(...)");
            ah0.v.V(new vh4.h0(webView, str));
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
        }
    }

    public final void r(String query, String custom) {
        BaseWebSearchWebView webView;
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(custom, "custom");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("query", query);
            jSONObject.put("custom", custom);
        } catch (Exception unused) {
        }
        vh4.c cVar = this.f381850a;
        if (cVar == null || (webView = cVar.getWebView()) == null) {
            return;
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onSearchInputChange", string);
            String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onSearchInputChange", "onSearchInputChange", string}, 3));
            kotlin.jvm.internal.o.f(str, "format(...)");
            ah0.v.V(new vh4.h0(webView, str));
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
        }
    }

    public final void s(String query, String custom, Integer num) {
        BaseWebSearchWebView webView;
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(custom, "custom");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("query", query);
            jSONObject.put("custom", custom);
            if (num != null) {
                jSONObject.put("fromRecommendSearchQuery", num.intValue());
            }
        } catch (Exception unused) {
        }
        vh4.c cVar = this.f381850a;
        if (cVar == null || (webView = cVar.getWebView()) == null) {
            return;
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onSearchInputConfirm", string);
            String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onSearchInputConfirm", "onSearchInputConfirm", string}, 3));
            kotlin.jvm.internal.o.f(str, "format(...)");
            ah0.v.V(new vh4.h0(webView, str));
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
        }
    }

    @JavascriptInterface
    public String setSearchInputWord(String str) {
        m2.j(this.f364846f, "setSearchInputWord " + str, null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            ah0.v.V(new x(this, jSONObject.optString("word", ""), jSONObject.optBoolean("isInputChange", false)));
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public String startSearchItemDetailPage(String str) {
        m2.j(this.f364846f, "startSearchItemDetailPage " + str, null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            int iOptInt2 = jSONObject.optInt("type", 0);
            int iOptInt3 = jSONObject.optInt("subType", 0);
            String strOptString = jSONObject.optString("srcUserName", "");
            String strOptString2 = jSONObject.optString("jumpUrl", "");
            String strOptString3 = jSONObject.optString("cookie", "");
            String strOptString4 = jSONObject.optString("publishId", "");
            int iOptInt4 = jSONObject.optInt("payScene", 0);
            w wVar = f364845g;
            if (iOptInt2 == 1) {
                wVar.b(jSONObject);
            } else if (iOptInt2 == 2 || iOptInt2 == 4 || iOptInt2 == 16) {
                kotlin.jvm.internal.o.d(strOptString2);
                kotlin.jvm.internal.o.d(strOptString4);
                kotlin.jvm.internal.o.d(strOptString);
                kotlin.jvm.internal.o.d(strOptString3);
                w.a(wVar, strOptString2, strOptString4, iOptInt4, strOptString, iOptInt, iOptInt3, strOptString3);
            }
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    public final void t(String json) {
        BaseWebSearchWebView webView;
        kotlin.jvm.internal.o.g(json, "json");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("json", json);
        } catch (Exception unused) {
        }
        vh4.c cVar = this.f381850a;
        if (cVar == null || (webView = cVar.getWebView()) == null) {
            return;
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onSearchSuggestionDataReady", string);
            String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onSearchSuggestionDataReady", "onSearchSuggestionDataReady", string}, 3));
            kotlin.jvm.internal.o.f(str, "format(...)");
            ah0.v.V(new vh4.h0(webView, str));
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
        }
    }
}
