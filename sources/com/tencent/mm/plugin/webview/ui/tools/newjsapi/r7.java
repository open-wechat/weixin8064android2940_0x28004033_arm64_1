package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/r7;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class r7 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString data = (IPCString) obj;
        kotlin.jvm.internal.o.g(data, "data");
        try {
            JSONObject jSONObject = new JSONObject(data.f64406d);
            String strOptString = jSONObject.optString("action", "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenTingView", "action = " + strOptString, null);
            if (kotlin.jvm.internal.o.b(strOptString, "openCategory")) {
                kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new t7(jSONObject, rVar, null), 2, null);
            } else if (kotlin.jvm.internal.o.b(strOptString, "openProfile")) {
                u7.e(u7.f176432d, jSONObject, rVar);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenTingView", "OpenTingView not support action", null);
                if (rVar != null) {
                    rVar.a(new IPCBoolean(false));
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenTingView", e16, "open fail", new Object[0]);
            if (rVar != null) {
                rVar.a(new IPCBoolean(false));
            }
        }
    }
}
