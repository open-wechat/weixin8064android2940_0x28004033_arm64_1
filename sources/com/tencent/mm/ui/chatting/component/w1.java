package com.tencent.mm.ui.chatting.component;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f188282d;

    public w1(g2 g2Var, String str) {
        this.f188282d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.e2 e2VarG0;
        ArrayList arrayList = (ArrayList) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().q(null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "checkConversationsForMigration conversation size:%s", Integer.valueOf(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!com.tencent.mm.storage.d3.h4(str) && !com.tencent.mm.sdk.platformtools.x8.D0(this.f188282d, str) && (e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str)) != null) {
                if (e2VarG0.field_openIMRoomMigrateStatus == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "checkConversationsForMigration %s", str);
                    ((nm.j) bv4.n0.c(nm.j.class)).ma().c(str, e2VarG0.field_associateOpenIMRoomName);
                }
            }
        }
    }
}
