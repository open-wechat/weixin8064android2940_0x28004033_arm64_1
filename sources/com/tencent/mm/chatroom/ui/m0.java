package com.tencent.mm.chatroom.ui;

import java.util.LinkedList;
import wq4.e80;
import wq4.oh5;

/* loaded from: classes7.dex */
public class m0 extends ns4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f61373e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61374f;

    public m0(ChatroomInfoUI chatroomInfoUI, String str, String str2) {
        this.f61374f = chatroomInfoUI;
        this.f61372d = str;
        this.f61373e = str2;
    }

    @Override // ns4.b
    public void a(int i16, int i17, String str, ns4.b bVar) {
        ns4.f fVar = (ns4.f) bVar;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[2] = str;
        objArr[3] = fVar != null ? Integer.valueOf(fVar.f314069a) : "null";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "deleteChatroomImp errType:%s errCode:%s errMsg:%s ret:%s", objArr);
        ChatroomInfoUI chatroomInfoUI = this.f61374f;
        if (!com.tencent.mm.storage.d3.A4(chatroomInfoUI.B)) {
            chatroomInfoUI.Z6();
            if (this.f314069a == 0) {
                ChatroomInfoUI.Q6(chatroomInfoUI, this.f61373e);
                return;
            } else {
                ChatroomInfoUI.P6(chatroomInfoUI, fVar);
                return;
            }
        }
        if (this.f314069a != 0) {
            chatroomInfoUI.Z6();
            ChatroomInfoUI.P6(chatroomInfoUI, fVar);
            return;
        }
        e80 e80Var = new e80();
        oh5 oh5Var = new oh5();
        String str2 = this.f61372d;
        oh5Var.f406577d = str2 != null ? str2 : "";
        oh5Var.f406578e = true;
        e80Var.f398008d = oh5Var;
        ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).getClass();
        com.tencent.mm.roomsdk.model.factory.h hVar = new com.tencent.mm.roomsdk.model.factory.h(true);
        chatroomInfoUI.U = hVar;
        s53.h0 h0Var = new s53.h0(7, e80Var);
        LinkedList linkedList = new LinkedList();
        linkedList.add(h0Var);
        hVar.f181784f = new lv0.k(linkedList);
        com.tencent.mm.roomsdk.model.factory.a aVar = chatroomInfoUI.U;
        aVar.f181771d = new l0(this);
        aVar.b();
    }
}
