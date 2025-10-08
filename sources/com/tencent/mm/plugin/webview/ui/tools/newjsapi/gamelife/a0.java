package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/a0;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GetSessionIdParams;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GetGamelifeSessionIdData;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes9.dex */
final class a0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        GetSessionIdParams getSessionIdParams = (GetSessionIdParams) obj;
        if (getSessionIdParams != null) {
            ((ow2.h) ((dw2.e0) bv4.n0.c(dw2.e0.class))).aa(getSessionIdParams.f176035d, getSessionIdParams.f176036e, getSessionIdParams.f176037f, null, new z(rVar));
        } else if (rVar != null) {
            rVar.a(new GetGamelifeSessionIdData("", "system err", false));
        }
    }
}
