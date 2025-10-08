package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u8 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176434e;

    public u8(gj4.j jVar, gj4.y2 y2Var) {
        this.f176433d = jVar;
        this.f176434e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        JsApiPostFinderDanmuku$PostDanmakuData jsApiPostFinderDanmuku$PostDanmakuData = (JsApiPostFinderDanmuku$PostDanmakuData) obj;
        gj4.j jVar = this.f176433d;
        gj4.y2 y2Var = this.f176434e;
        try {
            JSONObject jSONObject = new JSONObject(jsApiPostFinderDanmuku$PostDanmakuData.f175844d);
            HashMap map = new HashMap();
            int i16 = 0;
            try {
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e16);
            }
            int i17 = jSONObject.has("businessType") ? jSONObject.getInt("businessType") : 0;
            map.put("businessType", Integer.valueOf(i17));
            try {
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
            }
            String string = jSONObject.has("finderJumpId") ? jSONObject.getString("finderJumpId") : null;
            if (string == null) {
                string = "";
            }
            map.put("finderJumpId", string);
            try {
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e18);
            }
            int i18 = jSONObject.has("commentScene") ? jSONObject.getInt("commentScene") : 0;
            map.put("commentScene", Integer.valueOf(i18));
            try {
            } catch (Exception e19) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e19);
            }
            int i19 = jSONObject.has("actionType") ? jSONObject.getInt("actionType") : 0;
            map.put("actionType", Integer.valueOf(i19));
            try {
            } catch (Exception e26) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e26);
            }
            String string2 = jSONObject.has("content") ? jSONObject.getString("content") : null;
            if (string2 == null) {
                string2 = "";
            }
            map.put("content", string2);
            try {
                if (jSONObject.has("actionType")) {
                    i16 = jSONObject.getInt("actionType");
                }
            } catch (Exception e27) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e27);
            }
            if (i16 == 1) {
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
                return;
            }
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", map);
        } catch (Exception unused) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        }
    }
}
