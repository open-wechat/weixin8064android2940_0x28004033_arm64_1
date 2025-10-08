package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.k8;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import org.json.JSONArray;
import r53.i3;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/s;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/DeleteMsgParams;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GamelifeGeneralReturnParam;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
final class s implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        DeleteMsgParams deleteMsgParams = (DeleteMsgParams) obj;
        if (deleteMsgParams == null) {
            if (rVar != null) {
                rVar.a(new GamelifeGeneralReturnParam(false, "system err"));
                return;
            }
            return;
        }
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        boolean z16 = deleteMsgParams.f175997f;
        String str = deleteMsgParams.f175995d;
        if (z16) {
            k8VarKa.R0(str);
            return;
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray(deleteMsgParams.f175996e);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        je.e.b(jSONArray, new r(deleteMsgParams, arrayList, c0Var));
        if (c0Var.f292771d) {
            if (rVar != null) {
                rVar.a(new GamelifeGeneralReturnParam(false, "deletefail"));
                return;
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(sn0.g0.U0.b(str, ((Number) it.next()).longValue())));
        }
        if (rVar != null) {
            rVar.a(new GamelifeGeneralReturnParam(true, "delete ok"));
        }
    }
}
