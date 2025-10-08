package com.tencent.mm.plugin.webview.webcompt;

import android.net.Uri;
import com.tencent.mm.plugin.webview.core.f3;
import com.tencent.mm.plugin.webview.core.g3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import java.io.ByteArrayInputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.bx6;
import wq4.nh5;
import wq4.sz2;

/* loaded from: classes6.dex */
public final class g1 extends g3 {
    @Override // com.tencent.mm.plugin.webview.core.g3
    public com.tencent.xweb.y0 f(WebView webview, com.tencent.xweb.x0 request) {
        com.tencent.xweb.y0 y0Var;
        kotlin.jvm.internal.o.g(webview, "webview");
        kotlin.jvm.internal.o.g(request, "request");
        String string = request.getUrl().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        h0 h0Var = f1.f177608e;
        if (!wk5.i0.w(string, "webcompt://", false)) {
            return null;
        }
        gj4.m mVarG0 = c().g0();
        kotlin.jvm.internal.o.e(mVarG0, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
        y1 y1VarX = mVarG0.x();
        if (y1VarX == null) {
            return null;
        }
        f1 f1VarC = y1VarX.c();
        f1VarC.getClass();
        Uri url = request.getUrl();
        String host = url.getHost();
        if (host == null) {
            host = "";
        }
        m2.j("MicroMsg.WebComponent", "getInterceptResponse " + url, null);
        b bVar = b.E;
        s1 s1Var = f1VarC.f177623b;
        s1Var.a(bVar);
        k0 k0Var = (k0) f1VarC.k().get(host);
        if (k0Var != null) {
            StringBuilder sb6 = new StringBuilder("['");
            List list = (List) ((oh5.n) f1.f177611h).getValue();
            SecureRandom secureRandom = new SecureRandom();
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] bArr = new byte[((Number) it.next()).intValue()];
                secureRandom.nextBytes(bArr);
                arrayList.add(ph5.z.V(bArr, "", null, null, 0, null, b1.f177576d, 30, null));
            }
            sb6.append(ph5.n0.e0(arrayList, "','", null, null, 0, null, null, 62, null));
            sb6.append("']");
            String string2 = sb6.toString();
            m2.j("MicroMsg.WebComponent", "buildMatrix " + string2 + ", " + url, null);
            String strV = wk5.i0.v((String) ((oh5.n) f1.f177612i).getValue(), "$__IFRAME_MATRIX__$", string2, false, 4, null);
            String name = k0Var.f177650b.f416346d;
            kotlin.jvm.internal.o.f(name, "name");
            String strV2 = wk5.i0.v(strV, "$__WEB_COMPT_NAME__$", name, false, 4, null);
            f1VarC.h(k0Var.a(), "WeixinWebCompt.onBind.apply(WeixinWebCompt, " + string2 + ')');
            StringBuilder sb7 = new StringBuilder("ready to response ");
            sb7.append(url);
            m2.j("MicroMsg.WebComponent", sb7.toString(), null);
            byte[] bytes = strV2.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            y0Var = new com.tencent.xweb.y0("text/html", "utf8", new ByteArrayInputStream(bytes));
            k0Var.f177652d = true;
            s1Var.a(b.F);
        } else {
            s1Var.a(b.G);
            byte[] bytes2 = ("webCompt: " + host + " not found").getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
            y0Var = new com.tencent.xweb.y0("text/html", "utf8", new ByteArrayInputStream(bytes2));
        }
        return y0Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean j(String url, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(url, "url");
        h0 h0Var = f1.f177608e;
        return wk5.i0.w(url, "webcompt://", false);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean l(int i16, String reqUrl, sz2 resp) {
        byte[] bArrD;
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(resp, "resp");
        nh5 nh5Var = resp.D;
        if (nh5Var != null && (bArrD = yy0.j1.d(nh5Var)) != null) {
            try {
                bx6 bx6Var = new bx6();
                bx6Var.parseFrom(bArrD);
                String FullURL = resp.f410298d;
                kotlin.jvm.internal.o.f(FullURL, "FullURL");
                h1.a(FullURL, bx6Var.f395979d);
            } catch (Exception e16) {
                m2.n("MicroMsg.WebComponentInterceptor", e16, "parse WebComponentInfo", new Object[0]);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public f3 r(WebView webView, String url) {
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(url, "url");
        h0 h0Var = f1.f177608e;
        return wk5.i0.w(url, "webcompt://", false) ? new f3(true, false) : super.r(webView, url);
    }
}
