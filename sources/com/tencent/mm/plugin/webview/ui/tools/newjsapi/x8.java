package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/x8;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiPreRenderMiniProgram$PreRenderMiniProgramData;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class x8 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        boolean zE;
        String str;
        JsApiPreRenderMiniProgram$PreRenderMiniProgramData jsApiPreRenderMiniProgram$PreRenderMiniProgramData = (JsApiPreRenderMiniProgram$PreRenderMiniProgramData) obj;
        try {
            a9 a9Var = a9.f175870d;
            if (jsApiPreRenderMiniProgram$PreRenderMiniProgramData == null || (str = jsApiPreRenderMiniProgram$PreRenderMiniProgramData.f175846d) == null) {
                str = "";
            }
            zE = a9.e(a9Var, str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.prerenderMiniProgram", e16, "openFinderTopic exception", new Object[0]);
            zE = false;
        }
        if (rVar != null) {
            rVar.a(new IPCBoolean(zE));
        }
    }
}
