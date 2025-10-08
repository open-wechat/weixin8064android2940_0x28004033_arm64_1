package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/l1;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiGetFinderRedDot$GetFinderRedDotData;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class l1 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiGetFinderRedDot$GetFinderRedDotData jsApiGetFinderRedDot$GetFinderRedDotData = (JsApiGetFinderRedDot$GetFinderRedDotData) obj;
        try {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Cd(jsApiGetFinderRedDot$GetFinderRedDotData != null ? jsApiGetFinderRedDot$GetFinderRedDotData.f175818d : null, new k1(rVar));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiGetFinderRedDot", e16, "JsApiGetFinderRedDot exception", new Object[0]);
            if (rVar != null) {
                rVar.a(new IPCString(""));
            }
        }
    }
}
