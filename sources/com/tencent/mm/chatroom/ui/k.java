package com.tencent.mm.chatroom.ui;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61326d;

    public k(ChatroomInfoUI chatroomInfoUI) {
        this.f61326d = chatroomInfoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatroomInfoUI chatroomInfoUI = this.f61326d;
        if (chatroomInfoUI.G == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatroomInfoUI", "[updateRoomPref] member == null", null);
            return;
        }
        chatroomInfoUI.R = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().R0(this.f61326d.B);
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String str = this.f61326d.B;
        ((hw.a) iVar).getClass();
        List listM = nt0.s1.m(str);
        LinkedList<String> linkedList = new LinkedList();
        if (listM != null) {
            linkedList.addAll(listM);
        }
        this.f61326d.D = linkedList.size();
        LinkedList linkedList2 = new LinkedList();
        for (String str2 : linkedList) {
            if (this.f61326d.G.O0(str2) || this.f61326d.G.R0(str2)) {
                linkedList2.add(str2);
            }
        }
        if (this.f61326d.D > xp4.u1.L + 1) {
            LinkedList linkedList3 = new LinkedList(linkedList.subList(0, xp4.u1.L + 1));
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (!linkedList3.contains(str3)) {
                    linkedList3.add(0, str3);
                }
            }
            linkedList = linkedList3;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new j(this, linkedList));
    }
}
