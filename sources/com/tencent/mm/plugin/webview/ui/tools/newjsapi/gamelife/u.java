package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/u;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GetGamelifeConversationData;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes9.dex */
final class u implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Cursor all = ((cw2.m0) bv4.n0.c(cw2.m0.class)).ya().getAll();
        ArrayList arrayList = new ArrayList();
        all.moveToFirst();
        while (!all.isAfterLast()) {
            iw2.i iVar = new iw2.i();
            iVar.convertFrom(all);
            String field_sessionId = iVar.field_sessionId;
            kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
            int i16 = iVar.field_unReadCount;
            int i17 = (int) (iVar.field_updateTime / 1000);
            String field_editingMsg = iVar.field_editingMsg;
            kotlin.jvm.internal.o.f(field_editingMsg, "field_editingMsg");
            String field_selfUserName = iVar.field_selfUserName;
            kotlin.jvm.internal.o.f(field_selfUserName, "field_selfUserName");
            String field_talker = iVar.field_talker;
            kotlin.jvm.internal.o.f(field_talker, "field_talker");
            String field_digest = iVar.field_digest;
            kotlin.jvm.internal.o.f(field_digest, "field_digest");
            arrayList.add(new GamelifeConversationData(field_sessionId, i16, i17, field_editingMsg, 0, field_selfUserName, field_talker, field_digest));
            all.moveToNext();
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((GamelifeConversationData) it.next()).f176009d);
        }
        if (!arrayList2.isEmpty()) {
            new fw2.b(new LinkedList(arrayList2)).j().H(new t(arrayList, rVar));
        } else if (rVar != null) {
            rVar.a(new GetGamelifeConversationData(null, "no conversation", true));
        }
    }
}
