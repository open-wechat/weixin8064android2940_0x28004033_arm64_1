package vi4;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.WebViewTransHelper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.HashMap;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes6.dex */
public final class m0 implements androidx.lifecycle.y {

    /* renamed from: d */
    public final MMWebView f382861d;

    /* renamed from: e */
    public final String f382862e;

    /* renamed from: f */
    public String f382863f;

    /* renamed from: g */
    public final x f382864g;

    /* renamed from: h */
    public final String f382865h;

    /* renamed from: i */
    public final String f382866i;

    /* renamed from: m */
    public boolean f382867m;

    /* renamed from: n */
    public o f382868n;

    /* renamed from: o */
    public final androidx.lifecycle.j0 f382869o;

    /* renamed from: p */
    public final androidx.lifecycle.b0 f382870p;

    /* renamed from: q */
    public q2 f382871q;

    /* renamed from: r */
    public final long f382872r;

    /* renamed from: s */
    public final int f382873s;

    /* renamed from: t */
    public int f382874t;

    /* renamed from: u */
    public final vk4.g0 f382875u;

    /* renamed from: v */
    public final androidx.lifecycle.j0 f382876v;

    public m0(MMWebView webView) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(webView, "webView");
        this.f382861d = webView;
        this.f382862e = "MicroMsg.WebTransPageLogic";
        String string = a3.f181960a.getResources().getString(R.string.l70);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f382863f = string;
        this.f382864g = new x();
        this.f382865h = "jsapi/doTranslate.js";
        this.f382866i = "jsapi/preCheckNeedTrans.js";
        this.f382869o = new androidx.lifecycle.j0();
        androidx.lifecycle.b0 b0Var = new androidx.lifecycle.b0(this);
        this.f382870p = b0Var;
        b0Var.g(androidx.lifecycle.n.CREATED);
        this.f382872r = 500L;
        this.f382873s = 10;
        this.f382875u = new vk4.g0();
        this.f382876v = new androidx.lifecycle.j0();
    }

    public final void a(MMWebView mMWebView, String str, di5.a aVar) {
        try {
            mMWebView.evaluateJavascript(str, new g0(this, aVar));
            this.f382867m = true;
        } catch (Exception e16) {
            if (aVar != null) {
                aVar.invoke();
            }
            m2.e(this.f382862e, "execute js error! " + e16, null);
        }
    }

    public final String b(String str) {
        m2.j("MicroMsg.WebViewTransHelper", "getTransJS: %s", str);
        try {
            return new String(wm5.d.c(a3.f181960a.getAssets().open(str)), wk5.c.f393260a);
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewTransHelper", "tryInterceptBridgeScriptRequest, failed, ", e16);
            return "";
        }
    }

    public final void c(di5.a aVar) {
        m2.j(this.f382862e, "injectScriptAndStartTrans", null);
        this.f382869o.setValue(q0.f382893e);
        x xVar = this.f382864g;
        xVar.f382913d.g(androidx.lifecycle.n.STARTED);
        xVar.f382914e.observe(xVar, new i0(this));
        String strB = b(this.f382865h);
        boolean zK0 = x8.K0(strB);
        MMWebView mMWebView = this.f382861d;
        if (zK0) {
            m2.e("MicroMsg.WebViewTransHelper", "check js script is null, inject fail!", null);
        } else {
            o oVar = this.f382868n;
            if (x8.K0(oVar != null ? ((f1) oVar).f382841a.f171719o : null)) {
                m2.e("MicroMsg.WebViewTransHelper", "can't get random id from trans helper!", null);
            } else {
                o oVar2 = this.f382868n;
                kotlin.jvm.internal.o.d(oVar2);
                a(mMWebView, wk5.i0.r(strB, "__wx_trans_xxyy", ((f1) oVar2).f382841a.f171719o, false), null);
            }
        }
        a(mMWebView, "window.WeixinTranslate.startTrans()", aVar);
        o oVar3 = this.f382868n;
        if (oVar3 != null) {
            HashMap map = new HashMap();
            map.put("action", "trans");
            ((f1) oVar3).f382841a.f171711d.c("onCallWebTranslateApi", map);
        }
    }

    public final void d() {
        p0 p0Var;
        this.f382870p.g(androidx.lifecycle.n.STARTED);
        o oVar = this.f382868n;
        if (oVar != null) {
            WebViewTransHelper webViewTransHelper = ((f1) oVar).f382841a;
            if (webViewTransHelper.f171715h.getValue() == null) {
                p0Var = p0.f382887e;
            } else {
                Object value = webViewTransHelper.f171715h.getValue();
                kotlin.jvm.internal.o.d(value);
                p0Var = (p0) value;
            }
        } else {
            p0Var = null;
        }
        if (p0Var == p0.f382888f) {
            c(null);
        }
    }

    public final void e(String str) {
        q2 q2Var = this.f382871q;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f382871q = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new f0(2000L, this, null), 3, null);
        boolean zK0 = x8.K0(str);
        String str2 = this.f382862e;
        if (zK0) {
            m2.j(str2, "json.length == 0", null);
            return;
        }
        m2.j(str2, "replaceHTML: " + str, null);
        a(this.f382861d, "window.WeixinTranslate.replaceText(" + str + ')', null);
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f382870p;
    }
}
