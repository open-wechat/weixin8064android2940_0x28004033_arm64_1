package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.net.Uri;
import android.os.Bundle;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;

/* loaded from: classes.dex */
public final class x0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x0 f176501d = new x0();

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f176502e = oh5.h.a(w0.f176462d);

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        boolean z16;
        kotlin.jvm.internal.o.g(env, "env");
        gj4.g gVar = env.f247399d;
        kotlin.jvm.internal.o.g(msg, "msg");
        Bundle bundle = msg.f247560e;
        if (bundle == null || com.tencent.mm.sdk.platformtools.x8.K0(bundle.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME))) {
            try {
                Object obj = msg.f247333a.get("url");
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                String host = Uri.parse(str).getHost();
                if (com.tencent.mm.sdk.platformtools.x8.K0(host)) {
                    String strO = new com.tencent.mm.vfs.r6(vj0.b.h(), "websearch/template").o();
                    kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                    if (wk5.i0.w(str, "file://".concat(strO), false)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetAdIdInfo", "getAdIdInfo, isWebSearchUrl=true", null);
                    }
                } else {
                    z16 = ((List) ((oh5.n) f176502e).getValue()).contains(host);
                }
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiGetAdIdInfo", "getAdIdInfo but not valid host " + host, null);
                    gVar.c(msg.f247558c, msg.f247564i + ":fail invalid host", null);
                    return false;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiGetAdIdInfo", "getAdIdInfo ex " + e16.getMessage(), null);
                gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
                return false;
            }
        }
        ah0.v.J(null, new v0(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 375;
    }

    @Override // gj4.q2
    public String c() {
        return "getAdIdInfo";
    }
}
