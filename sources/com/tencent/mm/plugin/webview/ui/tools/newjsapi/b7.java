package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/b7;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenFinderTopicView$OpenFinderTopicTaskData;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class b7 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws JSONException {
        boolean z16;
        JsApiOpenFinderTopicView$OpenFinderTopicTaskData jsApiOpenFinderTopicView$OpenFinderTopicTaskData = (JsApiOpenFinderTopicView$OpenFinderTopicTaskData) obj;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("extInfo", new JSONObject(jsApiOpenFinderTopicView$OpenFinderTopicTaskData != null ? jsApiOpenFinderTopicView$OpenFinderTopicTaskData.f175837d : null));
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1 a1Var = b32.a1.f11528a;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            pp2.m9.f(a1Var, context, jSONObject.toString(), null, 4, null);
            z16 = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenFinderTopicView", e16, "openFinderTopic exception", new Object[0]);
            z16 = false;
        }
        if (rVar != null) {
            rVar.a(new IPCBoolean(z16));
        }
    }
}
