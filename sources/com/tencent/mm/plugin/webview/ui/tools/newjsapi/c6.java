package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c6 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c6 f175918d = new c6();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws JSONException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderLiveGetTicket", "karlfeng openFinderLiveGetTicket", null);
        JSONObject jSONObject = new JSONObject();
        Object obj = msg.f247333a.get("noticeId");
        if (obj != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderLiveGetTicket", "noticeId: " + obj, null);
            jSONObject.put("noticeId", obj);
        }
        Object obj2 = msg.f247333a.get("appId");
        if (obj2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderLiveGetTicket", "appId: " + obj2, null);
            jSONObject.put("appId", obj2);
        }
        Object obj3 = msg.f247333a.get("wxData");
        if (obj3 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderLiveGetTicket", "wxData: " + obj3, null);
            jSONObject.put("wxData", obj3);
        }
        Object obj4 = msg.f247333a.get("preferEnterLive");
        if (obj4 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderLiveGetTicket", "preferEnterLive: " + obj4, null);
            jSONObject.put("preferEnterLive", obj4);
        }
        Object obj5 = msg.f247333a.get("noticeBusinessDic");
        if (obj5 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderLiveGetTicket", "noticeBusinessDic: " + obj5, null);
            jSONObject.put("noticeBusinessDic", obj5);
        }
        String strOptString = jSONObject.optString("noticeId");
        if (strOptString == null || strOptString.length() == 0) {
            env.f247399d.c(msg.f247558c, msg.f247564i + ":noticeId is empty", ph5.b1.d(new oh5.l("err_msg", "noticeId is empty")));
        }
        String str = com.tencent.mm.sdk.platformtools.z9.f182649a;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.ipcinvoker.extension.l.a(str, new JsApiOpenFinderLiveGetTicket$OpenFinderLiveGetTicketTaskData(string), z5.class, new b6(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 453;
    }

    @Override // gj4.q2
    public String c() {
        return "reserveChannelsLive";
    }
}
