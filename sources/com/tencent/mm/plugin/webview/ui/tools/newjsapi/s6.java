package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.wxmm.v2helper;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class s6 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final s6 f176386d = new s6();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderPostView", "openFinderPostView", null);
        String str = (String) msg.f247333a.get("jumpInfo");
        if (str == null) {
            str = "";
        }
        String str2 = (String) msg.f247333a.get("postInfo");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) msg.f247333a.get("callBackKey");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) msg.f247333a.get("optionalInfo");
        String str5 = str4 != null ? str4 : "";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("jumpInfo", new JSONObject(str));
        } catch (Throwable unused) {
        }
        try {
            jSONObject.put("postInfo", new JSONObject(str2));
        } catch (Throwable unused2) {
        }
        try {
            jSONObject.put("callBackKey", str3);
        } catch (Throwable unused3) {
        }
        try {
            jSONObject.put("optionalInfo", new JSONObject(str5));
        } catch (Throwable unused4) {
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderPostView", "openFinderPostView jumpInfo: " + ((String) msg.f247333a.get("jumpInfo")) + ", postInfo: " + ((String) msg.f247333a.get("postInfo")), null);
        StringBuilder sb6 = new StringBuilder("openFinderPostView json: ");
        sb6.append(jSONObject);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderPostView", sb6.toString(), null);
        String str6 = com.tencent.mm.sdk.platformtools.z9.f182649a;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.ipcinvoker.extension.l.a(str6, new JsApiOpenFinderPostView$OpenFinderViewTaskData(string), p6.class, new r6(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return v2helper.EMethodEhanceHeadsetEC;
    }

    @Override // gj4.q2
    public String c() {
        return "openFinderPostView";
    }
}
