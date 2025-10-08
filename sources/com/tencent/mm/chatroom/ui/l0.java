package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public class l0 extends ns4.f {

    /* renamed from: d */
    public final /* synthetic */ m0 f61349d;

    public l0(m0 m0Var) {
        this.f61349d = m0Var;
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "deleteChatroomImp2 errType:%s errCode:%s errMsg:%s ret:%s", objArr);
        m0 m0Var = this.f61349d;
        ChatroomInfoUI chatroomInfoUI = m0Var.f61374f;
        boolean z17 = ChatroomInfoUI.Y;
        chatroomInfoUI.Z6();
        int i18 = this.f314069a;
        ChatroomInfoUI chatroomInfoUI2 = m0Var.f61374f;
        if (i18 == 0) {
            ChatroomInfoUI.Q6(chatroomInfoUI2, m0Var.f61373e);
        } else {
            ChatroomInfoUI.P6(chatroomInfoUI2, fVar);
        }
    }
}
