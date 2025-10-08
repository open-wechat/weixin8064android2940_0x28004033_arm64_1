package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public class g0 extends ns4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61247d;

    public g0(ChatroomInfoUI chatroomInfoUI) {
        this.f61247d = chatroomInfoUI;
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "quitChatroom errType:%s errCode:%s errMsg:%s ret:%s", objArr);
        if (com.tencent.mm.storage.d3.A4(this.f61247d.B)) {
            if (this.f314069a == 0) {
                ((rd5.t0) rd5.t0.f344539d).g(new f0(this));
                return;
            } else {
                this.f61247d.Z6();
                ChatroomInfoUI.P6(this.f61247d, fVar);
                return;
            }
        }
        this.f61247d.Z6();
        if (this.f314069a == 0) {
            ChatroomInfoUI.O6(this.f61247d);
        } else {
            ChatroomInfoUI.P6(this.f61247d, fVar);
        }
    }
}
