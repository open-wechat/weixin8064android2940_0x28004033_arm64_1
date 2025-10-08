package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k2 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k2 f176166d = new k2();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("action");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "handleAdAction action: %s", str);
        boolean z16 = str == null || str.length() == 0;
        gj4.g gVar = env.f247399d;
        if (z16) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail action is empty", null);
            return true;
        }
        if (!kotlin.jvm.internal.o.b(str, "report")) {
            return false;
        }
        String str2 = (String) msg.f247333a.get("data");
        if (str2 == null || str2.length() == 0) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail data is empty", null);
        } else {
            JSONObject jSONObject = new JSONObject(str2);
            int iD1 = com.tencent.mm.sdk.platformtools.x8.D1(jSONObject.optString("logid"), 0);
            String strOptString = jSONObject.optString("logstr");
            kotlin.jvm.internal.o.d(strOptString);
            if (strOptString.length() > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(iD1, strOptString);
            }
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 367;
    }

    @Override // gj4.q2
    public String c() {
        return "handleAdAction";
    }
}
