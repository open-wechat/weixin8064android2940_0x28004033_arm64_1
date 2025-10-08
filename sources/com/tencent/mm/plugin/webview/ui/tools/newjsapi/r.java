package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.wxmm.v2helper;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class r extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r f176353d = new r();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws JSONException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiClearFinderRedDot", "cleanFinderRedDot", null);
        try {
            JSONObject jSONObject = new JSONObject();
            Object obj = msg.f247333a.get("businessType");
            if (obj != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiClearFinderRedDot", "businessType :" + obj, null);
                jSONObject.put("businessType", obj);
            }
            Object obj2 = msg.f247333a.get("redDotPath");
            if (obj2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiClearFinderRedDot", "redDotPath :" + obj2, null);
                jSONObject.put("redDotPath", obj2);
            }
            String str = com.tencent.mm.sdk.platformtools.z9.f182649a;
            String string = jSONObject.toString();
            if (string == null) {
                string = "";
            }
            com.tencent.mm.ipcinvoker.extension.l.a(str, new JsApiClearFinderRedDot$ClearFinderRedDotData(string), p.class, new q(env, msg));
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiClearFinderRedDot", e16, "handleMsg exception", new Object[0]);
            return true;
        }
    }

    @Override // gj4.q2
    public int b() {
        return v2helper.EMethodSetPlayerPreCorrectCofOff;
    }

    @Override // gj4.q2
    public String c() {
        return "cleanFinderRedDot";
    }
}
