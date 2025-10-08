package com.tencent.mm.ui.chatting.component;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f188227d;

    public v1(g2 g2Var, String str) {
        this.f188227d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.e2 e2VarG0;
        ArrayList arrayList = (ArrayList) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().q(null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "checkConversationsForGetRoomInfo conversation size:%s", Integer.valueOf(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!com.tencent.mm.storage.d3.h4(str) && !com.tencent.mm.sdk.platformtools.x8.D0(this.f188227d, str) && (e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str)) != null) {
                if ((((long) e2VarG0.field_chatroomStatus) & 2097152) == 2097152 && com.tencent.mm.sdk.platformtools.x8.K0(e2VarG0.field_associateOpenIMRoomName)) {
                    ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(str).m(str).b();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "checkConversationsForGetRoomInfo %s", str);
                }
            }
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_OPEN_IM_MIGRATE_CHECK_ALL_CONVERSATION_BOOLEAN_SYNC, Boolean.FALSE);
    }
}
