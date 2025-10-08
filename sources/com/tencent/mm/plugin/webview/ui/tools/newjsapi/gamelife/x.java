package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import com.tencent.mm.ipcinvoker.type.IPCString;
import java.util.LinkedList;
import kotlin.Metadata;
import org.json.JSONArray;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/x;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GetGamelifeContactData;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes7.dex */
final class x implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null) {
            if (rVar != null) {
                rVar.a(new GetGamelifeContactData(null, "system err", false));
                return;
            }
            return;
        }
        LinkedList linkedList = new LinkedList();
        je.e.b(new JSONArray(iPCString.f64406d), new v(linkedList));
        linkedList.toString();
        LinkedList linkedList2 = new LinkedList();
        ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).fa(linkedList, new w(linkedList, rVar, linkedList2));
    }
}
