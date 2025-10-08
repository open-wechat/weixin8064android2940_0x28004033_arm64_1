package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.autogen.events.JsSdkCgiReportEvent;
import dl.yh;

/* loaded from: classes6.dex */
public final class ja extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ja f176156d = new ja();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        gj4.g gVar = env.f247399d;
        kotlin.jvm.internal.o.g(msg, "msg");
        try {
            Object obj = msg.f247333a.get("businessId");
            int iD1 = com.tencent.mm.sdk.platformtools.x8.D1(obj instanceof String ? (String) obj : null, 0);
            Object obj2 = msg.f247333a.get("isBatchReport");
            int iD12 = com.tencent.mm.sdk.platformtools.x8.D1(obj2 instanceof String ? (String) obj2 : null, 0);
            Object obj3 = msg.f247333a.get("infoList");
            String strU1 = com.tencent.mm.sdk.platformtools.x8.u1(obj3 instanceof String ? (String) obj3 : null, "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSdkCgiReport", "bizId: " + iD1 + ", isBatchReport: " + iD12 + ", infoList: " + strU1, null);
            if (iD1 <= 0) {
                gVar.c(msg.f247558c, msg.f247564i + ":fail missing auguaments (cgiBizId)", null);
                return true;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strU1)) {
                gVar.c(msg.f247558c, msg.f247564i + ":fail missing auguaments (infoList)", null);
                return true;
            }
            JsSdkCgiReportEvent jsSdkCgiReportEvent = new JsSdkCgiReportEvent();
            yh yhVar = jsSdkCgiReportEvent.f51795g;
            yhVar.f214645a = iD1;
            yhVar.f214646b = iD12 == 1;
            yhVar.f214647c = strU1;
            jsSdkCgiReportEvent.e();
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiSdkCgiReport", e16, "JsApiSdkCgiReport handleMsg", new Object[0]);
            gVar.c(msg.f247558c, msg.f247564i + ":fail auguaments crash", null);
            return true;
        }
    }

    @Override // gj4.q2
    public int b() {
        return 537;
    }

    @Override // gj4.q2
    public String c() {
        return "sdkCgiReport";
    }
}
