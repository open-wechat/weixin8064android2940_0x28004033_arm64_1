package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetFlutterPluginApi;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetTapEventMessage;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/p3;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class p3 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        WxaLiteAppWidgetFlutterPluginApi wxaLiteAppWidgetFlutterPluginApi;
        Object objB = new com.google.gson.i().b(String.valueOf(jSONObject), Map.class);
        kotlin.jvm.internal.o.e(objB, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
        Map map = (Map) objB;
        com.tencent.mm.plugin.lite.ui.v1 v1Var = (com.tencent.mm.plugin.lite.ui.v1) com.tencent.mm.plugin.lite.w.f135849q.get(Long.valueOf(this.f134946e.f335423a));
        if (v1Var != null) {
            ((rd5.t0) rd5.t0.f344539d).B(new com.tencent.mm.plugin.lite.ui.u1(v1Var, "tap", map));
        }
        c();
        LiteAppCenter.ILiteAppUICallback uICallback = LiteAppCenter.getUICallback(this.f134946e.f335423a);
        WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = uICallback instanceof WxaLiteAppWidgetAdapter ? (WxaLiteAppWidgetAdapter) uICallback : null;
        WxaLiteAppWidgetTapEventMessage wxaLiteAppWidgetTapEventMessage = new WxaLiteAppWidgetTapEventMessage(this.f134946e.f335423a, map);
        if (wxaLiteAppWidgetAdapter == null || (wxaLiteAppWidgetFlutterPluginApi = wxaLiteAppWidgetAdapter.f27501o) == null) {
            return;
        }
        wxaLiteAppWidgetFlutterPluginApi.tapEvent(wxaLiteAppWidgetTapEventMessage, new o3(this));
    }
}
