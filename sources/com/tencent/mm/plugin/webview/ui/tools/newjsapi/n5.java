package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n5 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n5 f176262d = new n5();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws JSONException {
        gj4.y2 y2Var;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        Object obj2 = msg.f247333a.get("sceneNote");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null) {
            str2 = "";
        }
        Object obj3 = msg.f247333a.get("relativeURL");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (str3 == null) {
            str3 = "";
        }
        Object obj4 = msg.f247333a.get("appVersion");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        if (str4 == null) {
            str4 = "";
        }
        Object obj5 = msg.f247333a.get("nativeExtraData");
        String str5 = obj5 instanceof String ? (String) obj5 : null;
        if (str5 == null) {
            str5 = "";
        }
        Object obj6 = msg.f247333a.get("privateExtraData");
        String str6 = obj6 instanceof String ? (String) obj6 : null;
        if (str6 == null) {
            str6 = "";
        }
        Object obj7 = msg.f247333a.get(WxaLiteAppInfo.KEY_EXTRA_DATA);
        String str7 = obj7 instanceof String ? (String) obj7 : null;
        if (str7 == null) {
            str7 = "";
        }
        Object obj8 = msg.f247333a.get("sourceAppId");
        String str8 = obj8 instanceof String ? (String) obj8 : null;
        if (str8 == null) {
            str8 = "";
        }
        String str9 = str8;
        boolean zY = com.tencent.mm.sdk.platformtools.x8.y((String) msg.f247333a.get("useDraft"), false);
        Object obj9 = msg.f247333a.get("mpPublishAction");
        String str10 = obj9 instanceof String ? (String) obj9 : null;
        if (str10 == null) {
            xj.n nVar = xj.o.f424060e;
            str10 = "openImage";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str);
            jSONObject.put("sceneNote", str2);
            jSONObject.put("relativeURL", str3);
            jSONObject.put("appVersion", str4);
            jSONObject.put("nativeExtraData", str5);
            jSONObject.put("privateExtraData", str6);
            jSONObject.put(WxaLiteAppInfo.KEY_EXTRA_DATA, str7);
            jSONObject.put("sourceAppId", str9);
            jSONObject.put("useDraft", zY);
            jSONObject.put("mpPublishAction", str10);
            y2Var = msg;
        } catch (JSONException e16) {
            e = e16;
            y2Var = msg;
        }
        try {
            if (y2Var.f247333a.get("draftScene") instanceof String) {
                jSONObject.put("draftScene", y2Var.f247333a.get("draftScene"));
            }
            if (y2Var.f247333a.get("draftType") instanceof String) {
                jSONObject.put("draftType", com.tencent.mm.sdk.platformtools.x8.N(y2Var.f247333a.get("draftType"), 0));
            }
        } catch (JSONException e17) {
            e = e17;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenBizPublishImage", "generate json error: " + e, null);
            com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new IPCString(jSONObject.toString()), l5.class, new m5(env, y2Var));
            return true;
        }
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new IPCString(jSONObject.toString()), l5.class, new m5(env, y2Var));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 536;
    }

    @Override // gj4.q2
    public String c() {
        return "openBizPublishImage";
    }
}
