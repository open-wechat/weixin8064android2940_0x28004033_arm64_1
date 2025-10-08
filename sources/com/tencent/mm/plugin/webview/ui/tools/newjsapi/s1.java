package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/s1;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiGetNewLifeContact$NewLifeGetNewLifeContactData;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class s1 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws JSONException {
        String strSa;
        boolean z16;
        try {
            strSa = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(com.tencent.mm.sdk.platformtools.a3.f181960a);
            z16 = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiGetNewLifeContact", e16, "OpenNewLifeViewTask exception", new Object[0]);
            strSa = "";
            z16 = false;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("retCode", z16 ? 0 : -1);
        jSONObject.put(gl.d4.COL_USERNAME, strSa);
        if (rVar != null) {
            rVar.a(new IPCString(jSONObject.toString()));
        }
    }
}
