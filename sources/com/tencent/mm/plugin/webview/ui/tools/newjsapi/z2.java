package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/z2;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiHandleLiveCustomBusiness$HandleLiveCustomBusinessTaskData;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class z2 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws JSONException {
        String str;
        String str2;
        JsApiHandleLiveCustomBusiness$HandleLiveCustomBusinessTaskData jsApiHandleLiveCustomBusiness$HandleLiveCustomBusinessTaskData = (JsApiHandleLiveCustomBusiness$HandleLiveCustomBusinessTaskData) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleLiveCustomBusiness", "#HandleLiveCustomBusinessTask->invoke in mm process", null);
        try {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1 a1Var = b32.a1.f11528a;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String str3 = "";
            if (jsApiHandleLiveCustomBusiness$HandleLiveCustomBusinessTaskData == null || (str = jsApiHandleLiveCustomBusiness$HandleLiveCustomBusinessTaskData.f175823d) == null) {
                str = "";
            }
            if (jsApiHandleLiveCustomBusiness$HandleLiveCustomBusinessTaskData != null && (str2 = jsApiHandleLiveCustomBusiness$HandleLiveCustomBusinessTaskData.f175824e) != null) {
                str3 = str2;
            }
            a1Var.p(context, str, str3);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("retCode", 0);
            if (rVar != null) {
                rVar.a(new IPCString(jSONObject.toString()));
            }
        } catch (Exception e16) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("retCode", -1);
            if (rVar != null) {
                rVar.a(new IPCString(jSONObject2.toString()));
            }
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiHandleLiveCustomBusiness", e16, "#HandleLiveCustomBusinessTask invoke exception", new Object[0]);
        }
    }
}
