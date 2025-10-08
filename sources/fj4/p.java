package fj4;

import ah0.v;
import com.tencent.mm.plugin.webview.core.g3;
import com.tencent.mm.plugin.webview.ui.tools.newjsapi.g0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.h2;
import wk5.i0;
import wq4.sz2;

/* loaded from: classes6.dex */
public final class p extends g3 {
    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean l(int i16, String reqUrl, sz2 resp) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(resp, "resp");
        if (i16 != 11) {
            return false;
        }
        h0 h0Var = new h0();
        String url = c().f171880a.getUrl();
        h0Var.f292782d = url;
        boolean z16 = true;
        if (!i0.n(reqUrl, url, true)) {
            m2.e("MicroMsg.BizMpVideoInterceptor", "url changed after do get A8key, webUrl:" + ((String) h0Var.f292782d) + ", reqUrl:" + reqUrl, null);
            return false;
        }
        if ((resp.f410304m.f415633d & 2097152) > 0) {
            m2.j("MicroMsg.BizMpVideoInterceptor", "on spa auth resp handle start", null);
            kotlinx.coroutines.l.d(h2.f293122d, null, null, new o(resp, this, reqUrl, h0Var, null), 3, null);
            return true;
        }
        m2.j("MicroMsg.BizMpVideoInterceptor", "spa auth getA8key not allow", null);
        gj4.m jsApiHandler = c().g0();
        kotlin.jvm.internal.o.g(jsApiHandler, "jsApiHandler");
        String str = "doAuthCurrentUrl:fail a8key not allow";
        String str2 = com.tencent.mm.plugin.webview.ui.tools.newjsapi.h0.f176081e;
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            m2.j("MicroMsg.JsApiDoAuthCurrentUrl", "lastCallBackID is null", null);
        } else {
            v.V(new g0(jsApiHandler, str));
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean n() {
        String strA0 = c().a0();
        boolean z16 = true;
        if (strA0 != null && i0.w(strA0, "https", false)) {
            String strA02 = c().a0();
            if (strA02 == null || strA02.length() == 0) {
                return false;
            }
            m2.j("MicroMsg.BizMpVideoInterceptor", "RequestAuthCurrentUrl startGetA8Key:" + strA02, null);
            c().V0(strA02, true, 11);
            return true;
        }
        gj4.m jsApiHandler = c().g0();
        kotlin.jvm.internal.o.g(jsApiHandler, "jsApiHandler");
        String str = "doAuthCurrentUrl:fail url is invalid";
        String str2 = com.tencent.mm.plugin.webview.ui.tools.newjsapi.h0.f176081e;
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            m2.j("MicroMsg.JsApiDoAuthCurrentUrl", "lastCallBackID is null", null);
        } else {
            v.V(new g0(jsApiHandler, str));
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean s(int i16, boolean z16, String reqUrl, String fullUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        return !z16 && i16 == 11;
    }
}
