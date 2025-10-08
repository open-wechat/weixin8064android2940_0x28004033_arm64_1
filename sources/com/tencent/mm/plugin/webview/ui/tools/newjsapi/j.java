package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j f176133d = new j();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws JSONException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCallFinderJsHandler", "callFinderJsHandler", null);
        Object obj = msg.f247333a.get("businessType");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        Object obj2 = msg.f247333a.get("finderJumpId");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null) {
            str2 = "";
        }
        Object obj3 = msg.f247333a.get("commentScene");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (str3 == null) {
            str3 = "";
        }
        Object obj4 = msg.f247333a.get("status");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        String str5 = str4 != null ? str4 : "";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("businessType", str);
            jSONObject.put("finderJumpId", str2);
            jSONObject.put("commentScene", str3);
            jSONObject.put("status", str5);
        } catch (JSONException unused) {
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCallFinderJsHandler", "callFinderJsHandler json: " + jSONObject, null);
        String str6 = com.tencent.mm.sdk.platformtools.z9.f182649a;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.ipcinvoker.extension.l.a(str6, new JsApiCallFinderJsHandler$CallFinderJsHandlerTaskData(string), g.class, new i(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 480;
    }

    @Override // gj4.q2
    public String c() {
        return "callFinderJsHandler";
    }
}
