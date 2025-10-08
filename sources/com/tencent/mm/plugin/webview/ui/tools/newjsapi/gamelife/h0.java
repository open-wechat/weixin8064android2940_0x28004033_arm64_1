package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import gj4.x2;
import gj4.y2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import ph5.c1;

/* loaded from: classes4.dex */
public final class h0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f176058e;

    public h0(gj4.j jVar, y2 y2Var) {
        this.f176057d = jVar;
        this.f176058e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        GetGamelifeConversationData getGamelifeConversationData = (GetGamelifeConversationData) obj;
        boolean z16 = getGamelifeConversationData.f176024f;
        y2 y2Var = this.f176058e;
        gj4.j jVar = this.f176057d;
        String str = getGamelifeConversationData.f176023e;
        if (!z16) {
            jVar.f247399d.c(y2Var.f247558c, "gamelifeManager:fail " + str, null);
            return;
        }
        LinkedList linkedList = new LinkedList();
        List<GamelifeConversationData> list = getGamelifeConversationData.f176022d;
        if (list != null) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (GamelifeConversationData gamelifeConversationData : list) {
                arrayList.add(Boolean.valueOf(linkedList.add(x2.b(c1.j(new oh5.l("sessionId", gamelifeConversationData.f176009d), new oh5.l("unreadCount", Integer.valueOf(gamelifeConversationData.f176010e)), new oh5.l("lastMsgUpdateTime", Integer.valueOf(gamelifeConversationData.f176011f)), new oh5.l("draftMsg", gamelifeConversationData.f176012g), new oh5.l("draftMsgTime", Integer.valueOf(gamelifeConversationData.f176013h)), new oh5.l("selfUsername", gamelifeConversationData.f176014i), new oh5.l("talker", gamelifeConversationData.f176015m), new oh5.l("digest", gamelifeConversationData.f176016n))))));
            }
        }
        HashMap map = new HashMap();
        map.put("conversationList", linkedList);
        jVar.f247399d.c(y2Var.f247558c, "gamelifeManager:ok " + str, map);
    }
}
