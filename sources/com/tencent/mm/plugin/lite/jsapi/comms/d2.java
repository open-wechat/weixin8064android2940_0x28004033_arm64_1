package com.tencent.mm.plugin.lite.jsapi.comms;

import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/d2;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class d2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        boolean zDa = ((com.tencent.mm.storage.l4) ((com.tencent.mm.feature.emoji.api.c6) bv4.n0.c(com.tencent.mm.feature.emoji.api.c6.class))).da();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("privacySettingPage", zDa ? 1 : 0);
        jSONObject2.put("customEmoticonPage", zDa ? 1 : 0);
        jSONObject2.put("selfieEmoticonPage", zDa ? 1 : 0);
        jSONObject2.put("productEmoticonPage", 1);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("pageConfig", jSONObject2);
        this.f134946e.f(jSONObject3, false);
    }
}
