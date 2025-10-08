package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w9 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final w9 f176472d = new w9();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        v9 v9Var = new v9(env);
        int i16 = tj4.f.f365071a;
        tj4.a.a(70);
        String str = (String) msg.f247333a.get("key_request_full_url_query");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = String.format("&wx_header=1&pass_ticket=%s", str);
        }
        String str2 = msg.f247333a.get("url") + str;
        String str3 = (String) msg.f247333a.get(oa.b.METHOD);
        if (str3 == null) {
            str3 = "GET";
        }
        String str4 = str3;
        String str5 = (String) msg.f247333a.get("header");
        if (str5 == null) {
            str5 = "";
        }
        String str6 = (String) msg.f247333a.get("data");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TmplWebViewJsAPi", "[doRequest]url:%s", str2);
        String str7 = (String) msg.f247333a.get("key_request_header");
        if (str7 == null) {
            str7 = "";
        }
        HashMap map = new HashMap();
        try {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str7)) {
                JSONObject jSONObject = new JSONObject(str7);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next));
                }
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                JSONObject jSONObject2 = new JSONObject(str5);
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    map.put(next2, jSONObject2.optString(next2));
                }
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.TmplWebViewJsAPi", "", e16);
        }
        wi4.a.a(new tj4.d(str4, str2, map, str6, v9Var, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 331;
    }

    @Override // gj4.q2
    public String c() {
        return "request";
    }
}
