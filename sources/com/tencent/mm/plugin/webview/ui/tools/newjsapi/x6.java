package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/x6;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class x6 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData = (JsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData) obj;
        boolean z16 = false;
        if (jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData != null) {
            try {
                Intent intent = new Intent();
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(6, jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData.f175836f, 33, intent);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.a1 a1Var = b32.a1.f11528a;
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                a1Var.D(context, jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData.f175835e, jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData.f175834d, intent);
                z16 = true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenFinderTemplateSetView", e16, "openFinderTemplateSetView exception", new Object[0]);
            }
        }
        if (rVar != null) {
            rVar.a(new IPCBoolean(z16));
        }
    }
}
