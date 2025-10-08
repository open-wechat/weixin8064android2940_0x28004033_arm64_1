package rj4;

import com.tencent.mm.plugin.webview.core.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import sj1.c0;
import wk5.b0;

/* loaded from: classes6.dex */
public final class f extends n1 {

    /* renamed from: a */
    public final /* synthetic */ i f346614a;

    public f(i iVar) {
        this.f346614a = iVar;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void b(WebView webView, String str) {
        m2.j("MicroMsg.WebPrefetcherInterceptor", "onPageCommitVisible, url = %s", str);
        i iVar = this.f346614a;
        if (!iVar.f346623h) {
            iVar.c().f171880a.evaluateJavascript(b0.b("(function(p){\n                p.wx=p.wx||{};\n                p.wx.timeOrigin=" + iVar.c().U.f384033s + ";\n                p.wx.info=Object.assign(p.wx.info||{}, {\n                    preauth:" + iVar.f346619d + ",\n                    prefetch:" + iVar.f346618c + ",\n                    predns:" + iVar.f346620e + "\n                })\n                return p.wx.info;\n            })(window.performance);"), e.f346613a);
            iVar.f346623h = true;
            c0 c0Var = iVar.f346617b;
            if (c0Var != null) {
                sj4.i.a(sj4.h.f356850m, str, c0Var != null ? c0Var.f356761a : null, c0Var != null ? c0Var.f356769i : 0, c0Var != null ? c0Var.f356764d : 0, c0Var != null ? c0Var.f356768h : 0);
            }
            sj4.n.f356857a.b(sj4.a.f356806h, iVar.c().f171892g);
        }
        q qVar = iVar.f346624i;
        if (qVar == null) {
            return;
        }
        qVar.f346649l = false;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void c(WebView webView, String str) {
        m2.j("MicroMsg.WebPrefetcherInterceptor", "onPageFinished, url = %s", str);
        sj4.n.f356857a.b(sj4.a.f356807i, this.f346614a.c().f171892g);
        u uVar = this.f346614a.f346626k;
        String str2 = "dumpPrefetchLoadResPerformance prefetch: " + uVar.f346654a + ", enableLoadResOpt: true, loadContentCost: " + uVar.f346657d + ", loadResCostTotal: " + uVar.f346657d + ", loadResAvg: %s, url = %s";
        Object[] objArr = new Object[2];
        int i16 = uVar.f346659f;
        objArr[0] = i16 > 0 ? Long.valueOf(uVar.f346658e / i16) : null;
        objArr[1] = uVar.f346655b;
        m2.j("MicroMsg.WebPrefetcherResPerformanceHelper", str2, objArr);
        if (uVar.f346654a) {
            ((t0) t0.f344539d).g(new t(uVar));
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) throws JSONException {
        q qVar;
        StringBuilder sb6 = new StringBuilder("onPageStarted, prefetch: ");
        i iVar = this.f346614a;
        sb6.append(iVar.f346618c);
        sb6.append(", url = %s");
        m2.j("MicroMsg.WebPrefetcherInterceptor", sb6.toString(), str);
        sj4.n.f356857a.b(sj4.a.f356805g, iVar.c().f171892g);
        if (!iVar.f346618c || (qVar = iVar.f346624i) == null) {
            return;
        }
        m2.j("MicroMsg.WebPrefetcherJsApiHandler", "updateRandomStr isDgtVerify: " + qVar.f346647j, null);
        if (qVar.f346646i && qVar.f346647j) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("__event_id", "sys:updateRandomStr");
                jSONObject2.put("randomStr", qVar.f346648k);
                jSONObject.put("__json_message", jSONObject2);
                MMWebView mMWebView = qVar.f346640c;
                kotlin.jvm.internal.o.d(mMWebView);
                mMWebView.evaluateJavascript("javascript:WeixinPrefecherJSBridge._handleMessageFromWeixin(" + jSONObject + ')', new p());
            } catch (JSONException e16) {
                m2.n("MicroMsg.WebPrefetcherJsApiHandler", e16, "updateRandomStr exception", new Object[0]);
            }
        }
    }
}
