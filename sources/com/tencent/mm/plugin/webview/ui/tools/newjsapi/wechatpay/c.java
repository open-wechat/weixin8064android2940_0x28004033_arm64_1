package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import androidx.lifecycle.y;
import com.tencent.mm.plugin.appbrand.jsapi.pay.k0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.r0;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.widget.MMWebView;
import gj4.y2;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.o;
import ph5.c1;

/* loaded from: classes6.dex */
public final class c extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c f176485d = new c();

    public static final void e(c cVar, gj4.j jVar, String str) {
        gj4.m mVarG0;
        cVar.getClass();
        m2.j("MicroMsg.JsApiReportCrossPlatformPay", str + " onDestroy stopListen", null);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiReportCrossPlatformPayParameter("stopListen", str), n.class, b.f176484d);
        Map mapK = c1.k(new oh5.l("cmdId", "clientDidStopReportSessionId"));
        yb0.m2 m2VarA = jVar.a();
        if (m2VarA == null || (mVarG0 = ((q0) m2VarA).g0()) == null) {
            return;
        }
        mVarG0.n(k0.NAME, mapK);
    }

    @Override // gj4.q2
    public boolean a(final gj4.j env, y2 msg) {
        o.g(env, "env");
        o.g(msg, "msg");
        Object obj = msg.f247333a.get("type");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "1";
        }
        final String string = UUID.randomUUID().toString();
        o.f(string, "toString(...)");
        m2.j("MicroMsg.JsApiReportCrossPlatformPay", "JsApiReportCrossPlatformPay data:" + msg.f247333a + " uuid:" + string, null);
        MMWebView mMWebView = env.f247400e;
        Object activityContextIfHas = mMWebView != null ? mMWebView.getActivityContextIfHas() : null;
        if (activityContextIfHas instanceof y) {
            ((y) activityContextIfHas).getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay.JsApiReportCrossPlatformPay$setupLifecycleObserver$1
                @Override // androidx.lifecycle.f, androidx.lifecycle.h
                public void onDestroy(y owner) {
                    o.g(owner, "owner");
                    c.e(c.f176485d, env, string);
                }
            });
        }
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiReportCrossPlatformPayParameter(str, string), n.class, new a(env, string, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 531;
    }

    @Override // gj4.q2
    public String c() {
        return r0.NAME;
    }
}
