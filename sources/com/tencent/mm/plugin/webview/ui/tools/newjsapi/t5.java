package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/t5;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenFinderCreateAcctView$OpenFinderCreateAccountTaskData;", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class t5 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiOpenFinderCreateAcctView$OpenFinderCreateAccountTaskData jsApiOpenFinderCreateAcctView$OpenFinderCreateAccountTaskData = (JsApiOpenFinderCreateAcctView$OpenFinderCreateAccountTaskData) obj;
        try {
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((dz0.w6) f5Var).cb(context, null, jsApiOpenFinderCreateAcctView$OpenFinderCreateAccountTaskData != null ? jsApiOpenFinderCreateAcctView$OpenFinderCreateAccountTaskData.f175828d : null, false, new s5(rVar));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenFinderCreateAcctView", e16, "OpenFinderCreateAccountTask exception", new Object[0]);
            if (rVar != null) {
                rVar.a(new IPCInteger(0));
            }
        }
    }
}
