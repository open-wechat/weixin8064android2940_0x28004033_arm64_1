package ik4;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import android.webkit.JavascriptInterface;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.events.CircleToSearchWeb2ClientEvent;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.websearch.d1;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.fts.MMFTSSOSHomeWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.fts.s5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.z2;
import dz0.w6;
import dz0.x7;
import gl.d4;
import h21.e3;
import h21.f3;
import j11.w0;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import mh4.v0;
import mh4.y0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.w8;
import pp2.z8;
import sb0.d2;
import sb0.w1;
import wq4.kq2;
import wq4.kr2;
import wq4.yq0;

/* loaded from: classes9.dex */
public final class x extends vh4.j {

    /* renamed from: h */
    public static final e f270687h = new e(null);

    /* renamed from: i */
    public static final oh5.g f270688i = oh5.h.a(d.f270619d);

    /* renamed from: c */
    public final gj4.m f270689c;

    /* renamed from: d */
    public final oh5.g f270690d;

    /* renamed from: e */
    public final String f270691e;

    /* renamed from: f */
    public Map f270692f;

    /* renamed from: g */
    public boolean f270693g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(b uiComponent, gj4.m jsApiHandler) {
        super(uiComponent);
        kotlin.jvm.internal.o.g(uiComponent, "uiComponent");
        kotlin.jvm.internal.o.g(jsApiHandler, "jsApiHandler");
        this.f270689c = jsApiHandler;
        this.f270690d = oh5.h.a(j.f270640d);
        this.f270691e = "onDeviceMotionFired";
        ((HashMap) ((oh5.n) f270688i).getValue()).put(Integer.valueOf(hashCode()), new WeakReference(this));
    }

    @Override // vh4.j
    public boolean b(int i16, String feature, int i17) {
        kotlin.jvm.internal.o.g(feature, "feature");
        return (kotlin.jvm.internal.o.b(feature, "clearSearchBarFocus") || kotlin.jvm.internal.o.b(feature, "WebSearchJSApiGetSearchData")) && i17 <= 0;
    }

    @JavascriptInterface
    public final String callLiteAppConnectEvent(String str) throws JSONException {
        BaseWebSearchWebView webView;
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApi", "callLiteAppConnectEvent: " + str, null);
            if (str == null) {
                JSONObject jSONObjectF = f();
                jSONObjectF.put("err_msg", "params is null");
                String string = jSONObjectF.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                return string;
            }
            JSONObject jSONObject = new JSONObject(str);
            new WeakReference(this);
            vh4.c cVar = this.f381850a;
            if (cVar != null && (webView = cVar.getWebView()) != null) {
                ((w1) ((v0) bv4.n0.c(v0.class))).aa(jSONObject, new WeakReference(webView));
            }
            String string2 = g().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.WebSearchJSApi", "callLiteAppConnectEvent exp:" + e16, null);
            String string3 = f().toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            return string3;
        }
    }

    @JavascriptInterface
    public final String clearSearchBarFocus(String str) {
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "clearSearchBarFocus: " + str, null);
        ah0.v.V(new f(this));
        String string = g().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // vh4.j
    public boolean d() {
        return com.tencent.mm.app.x.INSTANCE.f51246n;
    }

    @JavascriptInterface
    public String deviceMotionMonitor(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th6) {
                    m2.e("MicroMsg.WebSearch.WebSearchJSApi", "deviceMotionMonitor err", th6);
                }
            } catch (Exception unused) {
                String string = f().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                return string;
            }
        } else {
            jSONObject = null;
        }
        String strOptString = jSONObject != null ? jSONObject.optString("action", "") : null;
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "deviceMotionMonitor = " + strOptString, null);
        if ("activate".equals(strOptString)) {
            if (s5.f174602e == null) {
                synchronized (s5.class) {
                    s5.f174602e = new s5();
                }
            }
            s5.f174602e.a(new h(this));
        } else if ("terminate".equals(strOptString)) {
            if (s5.f174602e == null) {
                synchronized (s5.class) {
                    s5.f174602e = new s5();
                }
            }
            s5 s5Var = s5.f174602e;
            s5Var.getClass();
            m2.j("WebSearchShakeCheckingManager", "stopCheck", null);
            wp4.d dVar = s5Var.f174603a;
            if (dVar != null) {
                dVar.c();
                s5Var.f174603a = null;
            }
            s5Var.f174606d = false;
            s5Var.f174605c = false;
        }
        String string2 = g().toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }

    @JavascriptInterface
    public final String dispatchLiteAppAction(String str) {
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApi", "dispatchLiteAppAction: " + str, null);
            ((w1) ((v0) bv4.n0.c(v0.class))).ga(new JSONObject(str), new i(new WeakReference(this)));
            String string = g().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.WebSearchJSApi", "dispatchLiteAppAction exp:" + e16, null);
            String string2 = f().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        }
    }

    @JavascriptInterface
    public final String disposeUniformReddot(String str) throws JSONException {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "disposeUniformReddot, reqData: " + str, null);
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.WebSearchJSApi", e16, "disposeUniformReddot", new Object[0]);
                String string = f().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                return string;
            }
        } else {
            jSONObject = null;
        }
        z8 z8VarKe = ((w6) ((f5) bv4.n0.c(f5.class))).ke();
        if (jSONObject != null && (strOptString = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH)) != null) {
            z8VarKe.Q(strOptString);
            m2.j("MicroMsg.WebSearch.WebSearchJSApi", "disposeUniformReddot, disposePath: ".concat(strOptString), null);
        }
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("paths")) != null) {
            if (!(jSONArrayOptJSONArray.length() > 0)) {
                jSONArrayOptJSONArray = null;
            }
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    String strOptString2 = jSONArrayOptJSONArray.optString(i16);
                    if (strOptString2 != null) {
                        z8VarKe.Q(strOptString2);
                        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "disposeUniformReddot, disposePath: " + strOptString2, null);
                    }
                }
            }
        }
        JSONObject jSONObjectG = g();
        jSONObjectG.putOpt("retCode", "0");
        String string2 = jSONObjectG.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "disposeUniformReddot, result: " + string2, null);
        return string2;
    }

    @JavascriptInterface
    public final String fetchUniformReddot(String str) throws JSONException {
        String strOptString;
        Iterator<String> itKeys;
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "fetchUniformReddot, reqData: " + str, null);
        if (str != null) {
            try {
                strOptString = new JSONObject(str).optString(ConstantsKinda.INTENT_LITEAPP_PATH);
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.WebSearchJSApi", e16, "fetchUniformReddot", new Object[0]);
                String string = f().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                return string;
            }
        } else {
            strOptString = null;
        }
        JSONObject json = strOptString != null ? h(strOptString).toJson() : null;
        JSONObject jSONObjectG = g();
        jSONObjectG.putOpt("retCode", "0");
        if (json != null && (itKeys = json.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectG.putOpt(next, json.opt(next));
            }
        }
        String string2 = jSONObjectG.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "fetchUniformReddot, result: " + string2, null);
        return string2;
    }

    @JavascriptInterface
    public final String fetchUniformReddotList(String str) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "fetchUniformReddotList, reqData: " + str, null);
        try {
            dz2.b bVar = new dz2.b();
            if (str != null && (jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("pathList")) != null) {
                if (!(jSONArrayOptJSONArray.length() > 0)) {
                    jSONArrayOptJSONArray = null;
                }
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i16);
                        if (strOptString != null) {
                            bVar.k().add(h(strOptString));
                        }
                    }
                }
            }
            JSONObject json = bVar.toJson();
            JSONObject jSONObjectG = g();
            jSONObjectG.putOpt("retCode", "0");
            Iterator<String> itKeys = json.keys();
            kotlin.jvm.internal.o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectG.putOpt(next, json.opt(next));
            }
            String string = jSONObjectG.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            m2.j("MicroMsg.WebSearch.WebSearchJSApi", "fetchUniformReddotList, result: " + string, null);
            return string;
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApi", e16, "fetchUniformReddotList", new Object[0]);
            String string2 = f().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        }
    }

    @JavascriptInterface
    public final String getContactMatchUserList(String str) throws JSONException {
        try {
            if (str == null) {
                JSONObject jSONObjectF = f();
                jSONObjectF.put("err", "params is null");
                String string = jSONObjectF.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                return string;
            }
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("query");
            kotlin.jvm.internal.o.d(strOptString);
            if (strOptString.length() == 0) {
                JSONObject jSONObjectF2 = f();
                jSONObjectF2.put("err", "query is empty");
                String string2 = jSONObjectF2.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                return string2;
            }
            List listA = ((d2) ((y0) ((oh5.n) this.f270690d).getValue())).a(strOptString, jSONObject.optLong("timeout", 2000L), jSONObject.optInt("limit", Integer.MAX_VALUE));
            JSONObject jSONObjectG = g();
            JSONArray jSONArray = new JSONArray();
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                jSONArray.put(((mh4.n0) it.next()).a());
            }
            jSONObjectG.put("matchUserList", jSONArray);
            String string3 = jSONObjectG.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            return string3;
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.WebSearchJSApi", "getContactMatchUserList err:" + e16, null);
            String string4 = f().toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            return string4;
        }
    }

    @JavascriptInterface
    public final String getNewLifeContact(String str) {
        String string = g().put(d4.COL_USERNAME, ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(a3.f181960a)).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @JavascriptInterface
    public final String getSearchData(String str) {
        try {
            Map mapE = zs4.b.e(new JSONObject(str), k.f270642d);
            ((HashMap) mapE).put("webview_instance_id", Integer.valueOf(hashCode()));
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).c(mapE);
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public final String getTeachSearchData(String str) {
        try {
            Map mapE = zs4.b.e(new JSONObject(str), l.f270644d);
            ((HashMap) mapE).put("webview_instance_id", Integer.valueOf(hashCode()));
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).getClass();
            ((com.tencent.mm.plugin.websearch.t0) bv4.n0.c(com.tencent.mm.plugin.websearch.t0.class)).Fa().f(mapE);
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    public final dz2.c h(String str) {
        kr2 kr2VarP0;
        dz2.c cVar = new dz2.c();
        cVar.k(str);
        cVar.o(false);
        if (x8.K0(str)) {
            return cVar;
        }
        ra raVarI0 = ((w6) ((f5) bv4.n0.c(f5.class))).ke().I0(str);
        dz2.a aVarI = (raVarI0 == null || (kr2VarP0 = raVarI0.P0(str)) == null) ? null : i(str, raVarI0, kr2VarP0, raVarI0.K.size());
        if (aVarI == null) {
            return cVar;
        }
        cVar.o(true);
        cVar.m(aVarI);
        return cVar;
    }

    @JavascriptInterface
    public final String handleCircleToSearchAction(String str) throws JSONException {
        String string;
        String str2 = "";
        try {
            JSONObject jSONObject = new JSONObject(str);
            b bVarJ = j();
            MMActivity mMActivityB = bVarJ != null ? bVarJ.B() : null;
            BaseSearchWebViewUI baseSearchWebViewUI = mMActivityB instanceof BaseSearchWebViewUI ? (BaseSearchWebViewUI) mMActivityB : null;
            boolean z16 = false;
            int i16 = baseSearchWebViewUI != null ? baseSearchWebViewUI.f174208g4 : 0;
            CircleToSearchWeb2ClientEvent circleToSearchWeb2ClientEvent = new CircleToSearchWeb2ClientEvent();
            dl.a3 a3Var = circleToSearchWeb2ClientEvent.f51408h;
            z2 z2Var = circleToSearchWeb2ClientEvent.f51407g;
            z2Var.f214694a = i16;
            z2Var.f214695b = jSONObject.optString("action", "");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && (string = jSONObjectOptJSONObject.toString()) != null) {
                str2 = string;
            }
            z2Var.f214696c = str2;
            circleToSearchWeb2ClientEvent.e();
            JSONObject jSONObjectG = g();
            String str3 = a3Var.f212276a;
            if (str3 != null) {
                if (str3.length() > 0) {
                    z16 = true;
                }
            }
            if (z16) {
                JSONObject jSONObject2 = new JSONObject(a3Var.f212276a);
                Iterator<String> itKeys = jSONObject2.keys();
                kotlin.jvm.internal.o.f(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectG.put(next, jSONObject2.get(next));
                }
            }
            String string2 = jSONObjectG.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        } catch (Exception unused) {
            String string3 = f().toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            return string3;
        }
    }

    @JavascriptInterface
    public final void handleVideoAction(String str) {
        Context activityContextIfHas;
        vh4.c cVar = this.f381850a;
        if (cVar == null) {
            activityContextIfHas = a3.f181960a;
        } else {
            BaseWebSearchWebView webView = cVar.getWebView();
            activityContextIfHas = webView != null ? webView.getActivityContextIfHas() : null;
            if (activityContextIfHas == null) {
                activityContextIfHas = a3.f181960a;
            }
        }
        gj4.m mVar = this.f270689c;
        mVar.f247425c = activityContextIfHas;
        mVar.d(gj4.z2.c("handleVideoAction", str, ""), m.f270646a);
    }

    public final dz2.a i(String str, ra raVar, kr2 kr2Var, int i16) {
        dz2.a aVarI;
        com.tencent.mm.protobuf.g byteString;
        try {
            dz2.a aVar = new dz2.a();
            String str2 = kr2Var.f403377i;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            aVar.s(str2);
            String field_tipsId = raVar.field_tipsId;
            kotlin.jvm.internal.o.f(field_tipsId, "field_tipsId");
            aVar.w(field_tipsId);
            aVar.t(kr2Var.f403372d);
            String str4 = kr2Var.f403374f;
            if (str4 == null) {
                str4 = "";
            }
            aVar.x(str4);
            String str5 = kr2Var.f403375g;
            if (str5 == null) {
                str5 = "";
            }
            aVar.p(str5);
            aVar.r(kr2Var.f403373e);
            kq2 kq2VarK0 = raVar.K0();
            String strI = (kq2VarK0 == null || (byteString = kq2VarK0.getByteString(4)) == null) ? null : byteString.i();
            if (strI != null) {
                str3 = strI;
            }
            aVar.o(str3);
            aVar.u(raVar.N.getInteger(9));
            if (!(str == null || str.length() == 0) && i16 > 0) {
                for (kr2 kr2Var2 : raVar.R0()) {
                    if (str.equals(kr2Var2.f403378m) && (aVarI = i(kr2Var2.f403377i, raVar, kr2Var2, i16 - 1)) != null) {
                        aVar.k().add(aVarI);
                    }
                }
            }
            return aVar;
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApi", e16, "createRedDotDetail", new Object[0]);
            return null;
        }
    }

    public final b j() {
        vh4.c cVar = this.f381850a;
        if (cVar instanceof b) {
            return (b) cVar;
        }
        return null;
    }

    public final void k(Map initParamsObj) throws JSONException {
        BaseWebSearchWebView webView;
        kotlin.jvm.internal.o.g(initParamsObj, "initParamsObj");
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "onUIInitJsApi ", null);
        this.f270692f = initParamsObj;
        if (this.f270693g) {
            JSONObject jSONObjectG = g();
            for (Map.Entry entry : initParamsObj.entrySet()) {
                jSONObjectG.put((String) entry.getKey(), entry.getValue());
            }
            vh4.c cVar = this.f381850a;
            if (cVar == null || (webView = cVar.getWebView()) == null) {
                return;
            }
            String string = jSONObjectG.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            try {
                m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onUiInit", string);
                String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onUiInit", "onUiInit", string}, 3));
                kotlin.jvm.internal.o.f(str, "format(...)");
                ah0.v.V(new vh4.h0(webView, str));
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
            }
        }
    }

    public final void l(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "onUniformReddotDataChanged, path: ".concat(path), null);
        try {
            String string = h(path).toJson().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            m2.j("MicroMsg.WebSearch.WebSearchJSApi", "onUniformReddotDataChanged, result: ".concat(string), null);
            ah0.v.V(new o(this, "onUniformReddotDataChanged", string));
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApi", e16, "onUniformReddotDataChanged", new Object[0]);
        }
    }

    @JavascriptInterface
    public final String observeUniformReddot(String str) throws JSONException {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        androidx.lifecycle.j0 j0VarAa;
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "observeUniformReddot, reqData: " + str, null);
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.WebSearchJSApi", e16, "observeUniformReddot", new Object[0]);
                String string = f().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                return string;
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("paths")) != null) {
            if (!(jSONArrayOptJSONArray.length() > 0)) {
                jSONArrayOptJSONArray = null;
            }
            if (jSONArrayOptJSONArray != null) {
                w8 w8Var = (w8) bv4.n0.c(w8.class);
                b bVarJ = j();
                MMActivity mMActivityB = bVarJ != null ? bVarJ.B() : null;
                if (mMActivityB != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i16);
                        if (strOptString != null && (j0VarAa = ((x7) w8Var).aa(strOptString)) != null) {
                            j0VarAa.observe(mMActivityB, new p(this, strOptString));
                        }
                    }
                }
            }
        }
        JSONObject jSONObjectG = g();
        jSONObjectG.putOpt("retCode", "0");
        String string2 = jSONObjectG.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "observeUniformReddot, result: " + string2, null);
        return string2;
    }

    @JavascriptInterface
    public String openTransparentWeApp(String str) {
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "openTransparentWeApp: " + str, null);
        JSONObject jSONObject = new JSONObject(str);
        w0 w0Var = new w0();
        w0Var.f275950a = jSONObject.optString("userName");
        w0Var.f275960f = jSONObject.optString("relativeURL");
        w0Var.f275967k = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
        w0Var.f275954c = com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.a(jSONObject.optString("envVersion"), com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.RELEASE).f77340d;
        if (!((oc) ((b5) bv4.n0.c(b5.class))).ma()) {
            w0Var.H = f3.TRANSPARENT;
            e3 e3Var = e3.DISABLED;
            w0Var.R = e3Var;
            w0Var.S = e3Var;
        }
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(a3.f181960a, w0Var);
        String string = g().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @JavascriptInterface
    public String preloadFinderFeed(String str) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        int iOptInt;
        long jLongValue;
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
            iOptInt = jSONObject.optInt("batchLoadScene", 0);
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApi", e16, "", new Object[0]);
        }
        if (jSONArrayOptJSONArray == null) {
            String string = g().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        }
        LinkedList linkedList = new LinkedList();
        int length = jSONArrayOptJSONArray.length();
        if (length > 20) {
            length = 20;
        }
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "preloadFinderFeed %s", str);
        for (int i16 = 0; i16 < length; i16++) {
            yq0 yq0Var = new yq0();
            Object obj = jSONArrayOptJSONArray.get(i16);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
            JSONObject jSONObject2 = (JSONObject) obj;
            String string2 = jSONObject2.getString("feedId");
            if (string2 != null) {
                jLongValue = string2.length() == 0 ? 0L : new BigInteger(string2).longValue();
            }
            yq0Var.set(0, Long.valueOf(jLongValue));
            yq0Var.set(1, jSONObject2.getString("encryptId"));
            yq0Var.set(2, jSONObject2.getString("nonceId"));
            linkedList.add(yq0Var);
        }
        ((w6) ((f5) bv4.n0.c(f5.class))).Sf(linkedList, 39, iOptInt);
        String string3 = g().toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        return string3;
    }

    @JavascriptInterface
    public final String querySearchWeb(String str) {
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "querySearchWeb: " + str, null);
        try {
            Map mapE = zs4.b.e(new JSONObject(str), t.f270679d);
            ((HashMap) mapE).put("webview_instance_id", Integer.valueOf(hashCode()));
            ((com.tencent.mm.plugin.websearch.r0) com.tencent.mm.plugin.webview.modeltools.z.sa()).a(mapE);
            String string = g().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.WebSearchJSApi", "querySearchWeb exp:" + e16, null);
            String string2 = f().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        }
    }

    @JavascriptInterface
    public final String registerNativeEventMonitor(String str) {
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "registerNativeEventMonitor " + str, null);
        b bVarJ = j();
        if (bVarJ != null) {
            bVarJ.p1();
        }
        String string = g().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @JavascriptInterface
    public final void setPreGetParams(String str) {
        ((rd5.t0) rd5.t0.f344539d).h(new u(str), "MicroMsg.WebSearch.WebSearchJSApi");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JavascriptInterface
    public final String showWebViewKeyboard(String str) throws JSONException {
        try {
            if (str == null) {
                JSONObject jSONObjectF = f();
                jSONObjectF.put("errMsg", "params is null");
                String string = jSONObjectF.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                return string;
            }
            String strOptString = new JSONObject(str).optString("action");
            b bVarJ = j();
            BaseWebSearchWebView webView = bVarJ != null ? bVarJ.getWebView() : null;
            b bVarJ2 = j();
            MMActivity mMActivityB = bVarJ2 != null ? bVarJ2.B() : null;
            if (webView == null) {
                JSONObject jSONObjectF2 = f();
                jSONObjectF2.put("errMsg", "webview not founded");
                String string2 = jSONObjectF2.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                return string2;
            }
            if (mMActivityB == null) {
                JSONObject jSONObjectF3 = f();
                jSONObjectF3.put("errMsg", "activity not founded");
                String string3 = jSONObjectF3.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                return string3;
            }
            if (strOptString != null) {
                switch (strOptString.hashCode()) {
                    case 3027047:
                        if (!strOptString.equals("blur")) {
                            break;
                        } else {
                            webView.clearFocus();
                            break;
                        }
                    case 3202370:
                        if (!strOptString.equals("hide")) {
                            break;
                        } else {
                            mMActivityB.hideVKB();
                            break;
                        }
                    case 3529469:
                        if (!strOptString.equals("show")) {
                            break;
                        } else {
                            Object systemService = mMActivityB.getSystemService("input_method");
                            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                            if (inputMethodManager != null) {
                                inputMethodManager.toggleSoftInput(0, 2);
                                break;
                            }
                        }
                        break;
                    case 97604824:
                        if (!strOptString.equals("focus")) {
                            break;
                        } else {
                            webView.requestFocus();
                            break;
                        }
                }
            }
            String string4 = g().toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            return string4;
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.WebSearchJSApi", "showWebViewKeyboard err:" + e16, null);
            String string5 = f().toString();
            kotlin.jvm.internal.o.f(string5, "toString(...)");
            return string5;
        }
    }

    @JavascriptInterface
    public final String startWebSearch(String str) throws JSONException {
        Context activityContextIfHas;
        try {
            if (str == null) {
                JSONObject jSONObjectF = f();
                jSONObjectF.put("errMsg", "params is null");
                String string = jSONObjectF.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                return string;
            }
            JSONObject jSONObject = new JSONObject(str);
            mh4.w0 w0Var = (mh4.w0) bv4.n0.c(mh4.w0.class);
            vh4.c cVar = this.f381850a;
            if (cVar == null) {
                activityContextIfHas = a3.f181960a;
            } else {
                BaseWebSearchWebView webView = cVar.getWebView();
                activityContextIfHas = webView != null ? webView.getActivityContextIfHas() : null;
                if (activityContextIfHas == null) {
                    activityContextIfHas = a3.f181960a;
                }
            }
            ((d1) w0Var).Ca(activityContextIfHas, jSONObject);
            String string2 = g().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.WebSearchJSApi", "startWebSearch err:" + e16, null);
            String string3 = f().toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            return string3;
        }
    }

    @JavascriptInterface
    public final String takeScreenshot(String str) {
        try {
            WeakReference weakReference = new WeakReference(this);
            b bVarJ = j();
            MMActivity mMActivityB = bVarJ != null ? bVarJ.B() : null;
            if (mMActivityB != null && (mMActivityB instanceof MMFTSSOSHomeWebViewUI)) {
                ah0.v.V(new w(mMActivityB, weakReference));
                String string = g().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                return string;
            }
            ah0.v.V(new n(this, com.tencent.mm.plugin.appbrand.screenshot.k0.NAME, new JSONObject()));
            String string2 = f().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        } catch (Exception unused) {
            ah0.v.V(new n(this, com.tencent.mm.plugin.appbrand.screenshot.k0.NAME, new JSONObject()));
            String string3 = f().toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            return string3;
        }
    }

    @JavascriptInterface
    public final String toggleFullScreen(String str) {
        if (!com.tencent.xweb.z2.k(2023)) {
            m2.e("MicroMsg.WebSearch.WebSearchJSApi", "toggleFullScreen fail:xwebsdk ver required", null);
            String string = f().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        }
        b bVarJ = j();
        MMActivity mMActivityB = bVarJ != null ? bVarJ.B() : null;
        BaseSearchWebViewUI baseSearchWebViewUI = mMActivityB instanceof BaseSearchWebViewUI ? (BaseSearchWebViewUI) mMActivityB : null;
        if (baseSearchWebViewUI == null) {
            String string2 = f().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        }
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApi", "toggleFullScreen: " + str, null);
            baseSearchWebViewUI.J9(-1.0f, 1.0f, new JSONObject(str).optInt("duration"), false);
            String string3 = g().toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            return string3;
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.WebSearchJSApi", "toggleFullScreen exp:" + e16, null);
            String string4 = f().toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            return string4;
        }
    }

    @JavascriptInterface
    public final String updateHalfScreen(String str) {
        b bVarJ = j();
        MMActivity mMActivityB = bVarJ != null ? bVarJ.B() : null;
        BaseSearchWebViewUI baseSearchWebViewUI = mMActivityB instanceof BaseSearchWebViewUI ? (BaseSearchWebViewUI) mMActivityB : null;
        if (baseSearchWebViewUI == null) {
            String string = f().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        }
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApi", "updateHalfScreen: " + str, null);
            JSONObject jSONObject = new JSONObject(str);
            baseSearchWebViewUI.J9((float) jSONObject.optDouble("height", -1.0d), (float) jSONObject.optDouble("heightRatio", 1.0d), jSONObject.optInt("duration"), jSONObject.optBoolean("draggableUpward", false));
            String string2 = g().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.WebSearchJSApi", "updateHalfScreen exp:" + e16, null);
            String string3 = f().toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            return string3;
        }
    }

    @JavascriptInterface
    public final String webViewUIReady(String str) throws JSONException {
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "webViewUIReady " + str, null);
        this.f270693g = true;
        b bVarJ = j();
        if (bVarJ != null) {
            bVarJ.U1();
        }
        Map map = this.f270692f;
        if (map != null) {
            k(map);
        }
        String string = g().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
