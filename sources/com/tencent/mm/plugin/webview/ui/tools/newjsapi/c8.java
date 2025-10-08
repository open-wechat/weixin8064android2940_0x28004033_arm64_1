package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/c8;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeCoinView$OpenWeCoinTaskData;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class c8 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws JSONException {
        boolean z16;
        JsApiOpenWeCoinView$OpenWeCoinTaskData jsApiOpenWeCoinView$OpenWeCoinTaskData = (JsApiOpenWeCoinView$OpenWeCoinTaskData) obj;
        try {
            new JSONObject().put("extInfo", new JSONObject(jsApiOpenWeCoinView$OpenWeCoinTaskData != null ? jsApiOpenWeCoinView$OpenWeCoinTaskData.f175843d : null));
            ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).h(com.tencent.mm.sdk.platformtools.a3.f181960a, null, "", 1, false, "");
            z16 = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenWeCoinView", e16, "OpenWeCoinTaskData exception", new Object[0]);
            z16 = false;
        }
        if (rVar != null) {
            rVar.a(new IPCBoolean(z16));
        }
    }
}
