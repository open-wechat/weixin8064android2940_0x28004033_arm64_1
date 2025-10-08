package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/d0;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class d0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Object obj2;
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            try {
                obj2 = bundle.get("actionName");
            } catch (Exception e16) {
                if (rVar != null) {
                    rVar.a(null);
                }
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiDispatchLiteAppAction", e16, "JsApiDispatchLiteAppAction exception", new Object[0]);
                return;
            }
        } else {
            obj2 = null;
        }
        String str = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = bundle != null ? bundle.get("option") : null;
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = bundle != null ? bundle.get("sourceAppId") : null;
        String str3 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = bundle != null ? bundle.get("data") : null;
        JSONObject jSONObject = new JSONObject(obj5 instanceof String ? (String) obj5 : null);
        if (str2 != null && wk5.n0.I(str2, "\"source\"", 0, false, 6, null) >= 0) {
            if (!(str == null || str.length() == 0)) {
                int iLb = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).lb(str3, str, jSONObject);
                if (iLb >= 0) {
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).fa(new c0(iLb, rVar));
                    return;
                } else {
                    if (rVar != null) {
                        rVar.a(null);
                        return;
                    }
                    return;
                }
            }
        }
        if (rVar != null) {
            rVar.a(null);
        }
    }
}
