package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class ha extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ha f176093d = new ha();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        gj4.g gVar = env.f247399d;
        kotlin.jvm.internal.o.g(msg, "msg");
        HashMap map = new HashMap();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSaveWaid", "h5 JsApiSaveWaid", null);
            kotlin.jvm.internal.o.f(msg.f247559d.toString(), "toString(...)");
            ((q90.f5) ((r90.w4) bv4.n0.c(r90.w4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("parseWaidFromJsApi", "com.tencent.mm.feature.sns.WaidHelperService");
            SnsMethodCalculate.markStartTimeMs("parseWaidFromJsApi", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            SnsMethodCalculate.markEndTimeMs("parseWaidFromJsApi", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            SnsMethodCalculate.markEndTimeMs("parseWaidFromJsApi", "com.tencent.mm.feature.sns.WaidHelperService");
            map.put("result", String.valueOf(0));
            gVar.c(msg.f247558c, msg.f247564i + ":ok", map);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSaveWaid", "h5 JsApiSaveWaid exp=" + e16, null);
            map.put("result", "0");
            gVar.c(msg.f247558c, msg.f247564i + ":fail", map);
            return false;
        }
    }

    @Override // gj4.q2
    public int b() {
        return 363;
    }

    @Override // gj4.q2
    public String c() {
        return com.tencent.mm.plugin.appbrand.jsapi.fc.NAME;
    }
}
