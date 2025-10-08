package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class v2 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final v2 f176443d = new v2();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws JSONException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        JSONObject jSONObject = msg.f247559d;
        if (jSONObject != null) {
            jSONObject.put("url", msg.f247333a.get("url"));
            ((nx.u0) ((ox.b2) bv4.n0.c(ox.b2.class))).fa(2, env.f247396a, jSONObject, new u2(env, msg), null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandleEcsAction", "handleMsg rawParams null", null);
        env.f247399d.c(msg.f247558c, msg.f247564i + ":fail rawParams is empty", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return q51.x1.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.o.NAME;
    }

    public final Map e(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return ph5.q0.f327432d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objE = jSONObject.get(next);
            kotlin.jvm.internal.o.d(next);
            if (objE instanceof JSONObject) {
                objE = e((JSONObject) objE);
            }
            kotlin.jvm.internal.o.d(objE);
            linkedHashMap.put(next, objE);
        }
        return linkedHashMap;
    }
}
