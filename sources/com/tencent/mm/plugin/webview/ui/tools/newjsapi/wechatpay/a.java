package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.appbrand.jsapi.pay.k0;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import gj4.y2;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class a implements r {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f176481d;

    /* renamed from: e */
    public final /* synthetic */ String f176482e;

    /* renamed from: f */
    public final /* synthetic */ y2 f176483f;

    public a(gj4.j jVar, String str, y2 y2Var) {
        this.f176481d = jVar;
        this.f176482e = str;
        this.f176483f = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        gj4.m mVarG0;
        JsApiReportCrossPlatformPayResponse jsApiReportCrossPlatformPayResponse = (JsApiReportCrossPlatformPayResponse) obj;
        gj4.j jVar = this.f176481d;
        MMWebView mMWebView = jVar.f247400e;
        if (!((mMWebView == null || mMWebView.f197979x) ? false : true)) {
            c.e(c.f176485d, jVar, this.f176482e);
            return;
        }
        String str = jsApiReportCrossPlatformPayResponse != null ? jsApiReportCrossPlatformPayResponse.f176480d : null;
        gj4.g gVar = jVar.f247399d;
        y2 y2Var = this.f176483f;
        if (str == null) {
            m2.e("MicroMsg.JsApiReportCrossPlatformPay", "callback sessionId is null", null);
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return;
        }
        m2.j("MicroMsg.JsApiReportCrossPlatformPay", "callback sessionId: ".concat(str), null);
        HashMap map = new HashMap();
        map.put("sessionId", str);
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        yb0.m2 m2VarA = jVar.a();
        if (m2VarA == null || (mVarG0 = ((q0) m2VarA).g0()) == null) {
            return;
        }
        mVarG0.n(k0.NAME, map);
    }
}
