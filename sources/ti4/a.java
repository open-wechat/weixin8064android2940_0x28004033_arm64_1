package ti4;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.app.l2;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.Arrays;
import mh4.m1;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.ax6;

/* loaded from: classes9.dex */
public abstract class a implements u0, l2 {

    /* renamed from: d */
    public o f364784d;

    public a(o oVar) {
        this.f364784d = oVar;
        j1.d().a(2975, this);
        com.tencent.mm.app.x.INSTANCE.a(this);
    }

    public final int a() {
        BaseWebSearchWebView webView;
        o oVar = this.f364784d;
        if (oVar == null || (webView = oVar.getWebView()) == null) {
            return -1;
        }
        return webView.hashCode();
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) throws JSONException {
        l lVarC;
        BaseWebSearchWebView webView;
        m2.j("MicroMsg.WebSearch.BaseWebSearchData", "onAppBackground " + str, null);
        o oVar = this.f364784d;
        if (oVar == null || (lVarC = oVar.c()) == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(EnvConsts.ACTIVITY_MANAGER_SRVNAME, str);
            jSONObject.put(AppMeasurement.Param.TIMESTAMP, kc.c());
            vh4.c cVar = lVarC.f381850a;
            if (cVar != null && (webView = cVar.getWebView()) != null) {
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                try {
                    m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onAppBackground", string);
                    String str2 = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onAppBackground", "onAppBackground", string}, 3));
                    kotlin.jvm.internal.o.f(str2, "format(...)");
                    ah0.v.V(new vh4.h0(webView, str2));
                } catch (Exception e16) {
                    m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
                }
            }
            kotlin.jvm.internal.o.f(lVarC.g().toString(), "toString(...)");
        } catch (Exception unused) {
            kotlin.jvm.internal.o.f(lVarC.f().toString(), "toString(...)");
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) throws JSONException {
        l lVarC;
        BaseWebSearchWebView webView;
        m2.j("MicroMsg.WebSearch.BaseWebSearchData", "onAppForeground " + str, null);
        o oVar = this.f364784d;
        if (oVar == null || (lVarC = oVar.c()) == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(EnvConsts.ACTIVITY_MANAGER_SRVNAME, str);
            jSONObject.put(AppMeasurement.Param.TIMESTAMP, kc.c());
            vh4.c cVar = lVarC.f381850a;
            if (cVar != null && (webView = cVar.getWebView()) != null) {
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                try {
                    m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onAppForeground", string);
                    String str2 = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onAppForeground", "onAppForeground", string}, 3));
                    kotlin.jvm.internal.o.f(str2, "format(...)");
                    ah0.v.V(new vh4.h0(webView, str2));
                } catch (Exception e16) {
                    m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
                }
            }
            kotlin.jvm.internal.o.f(lVarC.g().toString(), "toString(...)");
        } catch (Exception unused) {
            kotlin.jvm.internal.o.f(lVarC.f().toString(), "toString(...)");
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        l lVarC;
        String strM;
        l lVarC2;
        if (n1Var instanceof m1) {
            m1 m1Var = (m1) n1Var;
            if (m1Var.f305232h == a()) {
                ax6 ax6Var = (ax6) m1Var.f305229e.f66621b.f66604a;
                if (ax6Var != null) {
                    o oVar = this.f364784d;
                    if (oVar == null || (lVarC2 = oVar.c()) == null) {
                        strM = null;
                    } else {
                        if (str == null) {
                            str = "";
                        }
                        String str2 = ax6Var.f395165d;
                        if (str2 == null) {
                            str2 = "";
                        }
                        strM = lVarC2.m(i17, str, str2, ax6Var.f395166e);
                    }
                    if (strM != null) {
                        return;
                    }
                }
                o oVar2 = this.f364784d;
                if (oVar2 == null || (lVarC = oVar2.c()) == null) {
                    return;
                }
                lVarC.m(-1, "", "", m1Var.f305231g);
            }
        }
    }
}
