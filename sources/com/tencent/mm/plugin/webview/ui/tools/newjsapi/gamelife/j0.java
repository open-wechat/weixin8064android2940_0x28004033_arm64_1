package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import gj4.x2;
import gj4.y2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class j0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f176062e;

    public j0(gj4.j jVar, y2 y2Var) {
        this.f176061d = jVar;
        this.f176062e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        GetMsgList getMsgList = (GetMsgList) obj;
        HashMap map = new HashMap();
        LinkedList linkedList = new LinkedList();
        boolean z16 = getMsgList.f176029e;
        y2 y2Var = this.f176062e;
        gj4.j jVar = this.f176061d;
        String str = getMsgList.f176030f;
        if (!z16) {
            jVar.f247399d.c(y2Var.f247558c, "gamelifeManager:fail " + str, null);
            return;
        }
        List<GameLifeMsg> list = getMsgList.f176028d;
        if (list != null) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (GameLifeMsg gameLifeMsg : list) {
                HashMap map2 = new HashMap();
                map2.put("toUsername", gameLifeMsg.f175998d);
                map2.put("fromUsername", gameLifeMsg.f175999e);
                map2.put("messageTime", Double.valueOf(gameLifeMsg.f176000f));
                map2.put("content", gameLifeMsg.f176001g);
                map2.put("localMsgId", Integer.valueOf(gameLifeMsg.f176002h));
                map2.put("sessionId", gameLifeMsg.f176003i);
                map2.put("uiSendingStatus", Integer.valueOf(gameLifeMsg.f176004m));
                map2.put("msgSource", gameLifeMsg.f176005n);
                map2.put("appId", gameLifeMsg.f176006o);
                map2.put("messageType", Integer.valueOf(gameLifeMsg.f176007p));
                map2.put("rawMsgType", Integer.valueOf(gameLifeMsg.f176008q));
                arrayList.add(Boolean.valueOf(linkedList.add(x2.b(map2))));
            }
            map.put("messageList", linkedList);
        }
        jVar.f247399d.c(y2Var.f247558c, "gamelifeManager:ok " + str, map);
    }
}
