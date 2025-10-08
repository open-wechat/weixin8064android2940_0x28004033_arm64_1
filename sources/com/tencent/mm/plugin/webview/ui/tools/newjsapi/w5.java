package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w5 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final w5 f176468d = new w5();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws JSONException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderCreateAcctView", "OpenFinderCreateAcctView", null);
        try {
            JSONObject jSONObject = new JSONObject();
            Object obj = msg.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            if (obj != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderCreateAcctView", "OpenFinderCreateAcctView scene :" + obj, null);
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, obj);
            }
            Object obj2 = msg.f247333a.get("tipsWording");
            if (obj2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderCreateAcctView", "OpenFinderCreateAcctView tipsWording :" + obj2, null);
                jSONObject.put("tipsWording", obj2);
            }
            String str = com.tencent.mm.sdk.platformtools.z9.f182649a;
            String string = jSONObject.toString();
            if (string == null) {
                string = "";
            }
            com.tencent.mm.ipcinvoker.extension.l.a(str, new JsApiOpenFinderCreateAcctView$OpenFinderCreateAccountTaskData(string), t5.class, new v5(env, msg));
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenFinderCreateAcctView", e16, "handleMsg exception", new Object[0]);
            return true;
        }
    }

    @Override // gj4.q2
    public int b() {
        return 411;
    }

    @Override // gj4.q2
    public String c() {
        return "openFinderCreateAcctView";
    }
}
