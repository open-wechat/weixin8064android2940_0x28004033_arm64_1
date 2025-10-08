package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/p;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/AddConversationParams;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GamelifeGeneralReturnParam;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes9.dex */
final class p implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        AddConversationParams addConversationParams = (AddConversationParams) obj;
        if (addConversationParams == null) {
            if (rVar != null) {
                rVar.a(new GamelifeGeneralReturnParam(false, "system err"));
                return;
            }
            return;
        }
        iw2.t tVarGa = ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).ga();
        String str = addConversationParams.f175992d;
        iw2.i iVarG0 = tVarGa.G0(str);
        if (iVarG0.systemRowid != -1 && rVar != null) {
            rVar.a(new GamelifeGeneralReturnParam(false, "conversation already exist"));
        }
        iVarG0.field_digest = "";
        iVarG0.field_sessionId = str;
        iVarG0.field_talker = addConversationParams.f175994f;
        iVarG0.field_selfUserName = addConversationParams.f175993e;
        tVarGa.insert(iVarG0);
        if (rVar != null) {
            rVar.a(new GamelifeGeneralReturnParam(true, "add conversation"));
        }
    }
}
