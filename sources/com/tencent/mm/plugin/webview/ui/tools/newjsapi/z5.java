package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/z5;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenFinderLiveGetTicket$OpenFinderLiveGetTicketTaskData;", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class z5 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        String str;
        JsApiOpenFinderLiveGetTicket$OpenFinderLiveGetTicketTaskData jsApiOpenFinderLiveGetTicket$OpenFinderLiveGetTicketTaskData = (JsApiOpenFinderLiveGetTicket$OpenFinderLiveGetTicketTaskData) obj;
        if (jsApiOpenFinderLiveGetTicket$OpenFinderLiveGetTicketTaskData != null) {
            try {
                str = jsApiOpenFinderLiveGetTicket$OpenFinderLiveGetTicketTaskData.f175829d;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenFinderLiveGetTicket", e16, "openFinderLiveGetTicket exception", new Object[0]);
                if (rVar != null) {
                    rVar.a(new IPCInteger(-1000));
                    return;
                }
                return;
            }
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 != null) {
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((com.tencent.mm.feature.finder.live.v4) x0Var).Ye(context, str2, new x5(rVar), new y5(rVar), false);
        }
    }
}
