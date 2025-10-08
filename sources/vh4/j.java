package vh4;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.webkit.JavascriptInterface;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Arrays;
import mh4.l2;
import mh4.z0;
import org.json.JSONException;
import org.json.JSONObject;
import sb0.f2;
import sb0.g2;
import wq4.sv3;
import yt4.e1;

/* loaded from: classes9.dex */
public abstract class j {

    /* renamed from: a */
    public c f381850a;

    /* renamed from: b */
    public j f381851b;

    public j(c cVar) {
        this.f381850a = cVar;
    }

    public final String a() throws JSONException {
        BaseWebSearchWebView webView;
        BaseWebSearchWebView webView2;
        sv3 sv3VarI;
        ((g2) ((z0) n0.c(z0.class))).getClass();
        JSONObject jSONObject = null;
        if (((e1) ((yt4.n0) n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439608s) && (sv3VarI = l2.i()) != null) {
            jSONObject = new JSONObject();
            jSONObject.put("latitude", Float.valueOf(sv3VarI.f410223e));
            jSONObject.put("longitude", Float.valueOf(sv3VarI.f410222d));
            jSONObject.put("precision", sv3VarI.f410224f);
            jSONObject.put("macAddr", sv3VarI.f410225g);
            jSONObject.put("cellId", sv3VarI.f410226h);
            jSONObject.put("gpsSource", sv3VarI.f410227i);
            jSONObject.put("address", sv3VarI.f410228m);
        }
        if (jSONObject == null) {
            c cVar = this.f381850a;
            if (cVar != null && (webView = cVar.getWebView()) != null) {
                String string = f().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                try {
                    m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onCurrentLocationReady", string);
                    String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onCurrentLocationReady", "onCurrentLocationReady", string}, 3));
                    kotlin.jvm.internal.o.f(str, "format(...)");
                    ah0.v.V(new h0(webView, str));
                } catch (Exception e16) {
                    m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
                }
            }
            String string2 = f().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("json", jSONObject.toString());
        jSONObject2.put("ret", 0);
        c cVar2 = this.f381850a;
        if (cVar2 != null && (webView2 = cVar2.getWebView()) != null) {
            String string3 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            try {
                m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onCurrentLocationReady", string3);
                String str2 = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onCurrentLocationReady", "onCurrentLocationReady", string3}, 3));
                kotlin.jvm.internal.o.f(str2, "format(...)");
                ah0.v.V(new h0(webView2, str2));
            } catch (Exception e17) {
                m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e17, "notifyJsEvent", new Object[0]);
            }
        }
        String string4 = g().toString();
        kotlin.jvm.internal.o.f(string4, "toString(...)");
        return string4;
    }

    public boolean b(int i16, String feature, int i17) {
        kotlin.jvm.internal.o.g(feature, "feature");
        return false;
    }

    public String c(String str) {
        String string = f().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public abstract boolean d();

    public final void e(BaseWebSearchWebView baseWebSearchWebView, int i16) {
        if (baseWebSearchWebView != null) {
            JSONObject jSONObjectG = g();
            jSONObjectG.put("height", i16);
            String string = jSONObjectG.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            try {
                m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onGetKeyboardHeight", string);
                String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onGetKeyboardHeight", "onGetKeyboardHeight", string}, 3));
                kotlin.jvm.internal.o.f(str, "format(...)");
                ah0.v.V(new h0(baseWebSearchWebView, str));
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
            }
        }
    }

    public final JSONObject f() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ret", -1);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ret", 0);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @JavascriptInterface
    public String getCurrentLocation(String str) {
        try {
            boolean z16 = true;
            if (new JSONObject(str).optInt("needUpdate", 0) != 1) {
                z16 = false;
            }
            if (!z16) {
                return a();
            }
            z0 z0Var = (z0) n0.c(z0.class);
            i iVar = new i(this);
            ((g2) z0Var).getClass();
            f2 f2Var = new f2(iVar);
            ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
            ru0.p.d().i(f2Var, false);
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public final String getExpConfig(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("key", "");
            String strJ = qy1.d.g().j(strOptString, jSONObject.optString("defValue", ""), jSONObject.optInt("skipReport", -1) <= 0, true);
            PInt pInt = new PInt(0);
            PInt pInt2 = new PInt(0);
            if (strOptString != null) {
                m2.j("MicroMsg.WebSearch.MultiProcessWebSearchJSApi", "getExptInfo, ret: " + qy1.d.g().b(strOptString, pInt, pInt2), null);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("ret", "0");
            jSONObject2.putOpt("configResult", strJ);
            jSONObject2.putOpt("exptId", pInt);
            jSONObject2.putOpt("groupId", pInt2);
            m2.j("MicroMsg.WebSearch.MultiProcessWebSearchJSApi", "getExpConfig, key:" + strOptString + ", returnJsonObj: " + jSONObject2, null);
            String string = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        } catch (Exception unused) {
            String string2 = f().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        }
    }

    @JavascriptInterface
    public final String getKeyboardHeight(String str) throws JSONException {
        JSONObject jSONObjectG = g();
        c cVar = this.f381850a;
        jSONObjectG.put("height", cVar != null ? cVar.q2() : 0);
        String string = jSONObjectG.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @JavascriptInterface
    public final String getPermanentData(String str) throws JSONException {
        BaseWebSearchWebView webView;
        BaseWebSearchWebView webView2;
        m2.j("MicroMsg.WebSearch.MultiProcessWebSearchJSApi", "getPermanentData " + str, null);
        try {
            String strOptString = new JSONObject(str).optString("key", "");
            String strT = ((g2) ((z0) n0.c(z0.class))).aa().t(strOptString, "");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret", 0);
            jSONObject.put("key", strOptString);
            jSONObject.put("value", strT);
            c cVar = this.f381850a;
            if (cVar != null && (webView2 = cVar.getWebView()) != null) {
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                try {
                    m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onPermanentDataReady", string);
                    String str2 = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onPermanentDataReady", "onPermanentDataReady", string}, 3));
                    kotlin.jvm.internal.o.f(str2, "format(...)");
                    ah0.v.V(new h0(webView2, str2));
                } catch (Exception e16) {
                    m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
                }
            }
            String string2 = g().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        } catch (Exception unused) {
            c cVar2 = this.f381850a;
            if (cVar2 != null && (webView = cVar2.getWebView()) != null) {
                String string3 = f().toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                try {
                    m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onPermanentDataReady", string3);
                    String str3 = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onPermanentDataReady", "onPermanentDataReady", string3}, 3));
                    kotlin.jvm.internal.o.f(str3, "format(...)");
                    ah0.v.V(new h0(webView, str3));
                } catch (Exception e17) {
                    m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e17, "notifyJsEvent", new Object[0]);
                }
            }
            String string4 = f().toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            return string4;
        }
    }

    @JavascriptInterface
    public final String isActivityResume(String str) {
        BaseWebSearchWebView webView;
        Context context;
        c cVar = this.f381850a;
        if (cVar != null && (webView = cVar.getWebView()) != null && (context = webView.getContext()) != null && (context instanceof MutableContextWrapper)) {
            Context baseContext = ((MutableContextWrapper) context).getBaseContext();
            if ((baseContext instanceof AppCompatActivity) && ((AppCompatActivity) baseContext).getLifecycle().b() == androidx.lifecycle.n.RESUMED) {
                String string = g().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                return string;
            }
        }
        String string2 = f().toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }

    @JavascriptInterface
    public final String isAppForeground(String str) {
        return g().put("isAppForeground", d() ? 1 : 0).toString();
    }

    @JavascriptInterface
    public final String isSupportFeature(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            String strOptString = jSONObject.optString("feature", "");
            int iOptInt2 = jSONObject.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION, 0);
            kotlin.jvm.internal.o.d(strOptString);
            String string = b(iOptInt, strOptString, iOptInt2) ? g().toString() : f().toString();
            kotlin.jvm.internal.o.d(string);
            return string;
        } catch (Exception unused) {
            String string2 = f().toString();
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
    }

    @JavascriptInterface
    public final String removePermanentData(String str) {
        m2.j("MicroMsg.WebSearch.MultiProcessWebSearchJSApi", "removePermanentData " + str, null);
        try {
            ((g2) ((z0) n0.c(z0.class))).aa().remove(new JSONObject(str).optString("key", ""));
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public final String savePermanentData(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("key", "");
            String strOptString2 = jSONObject.optString("value", "");
            boolean zA = ((g2) ((z0) n0.c(z0.class))).aa().A(strOptString, strOptString2);
            m2.j("MicroMsg.WebSearch.MultiProcessWebSearchJSApi", "savePermanentData key:" + strOptString + " value:" + strOptString2 + " result:" + zA, null);
            return zA ? g().toString() : f().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }
}
