package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public class m implements ns4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61371a;

    public m(ChatroomInfoUI chatroomInfoUI) {
        this.f61371a = chatroomInfoUI;
    }

    @Override // ns4.c, ns4.b
    /* renamed from: b */
    public void a(int i16, int i17, String str, ns4.c cVar) {
        ChatroomInfoUI chatroomInfoUI = this.f61371a;
        com.tencent.mm.storage.e2 e2Var = chatroomInfoUI.G;
        if (e2Var != null) {
            chatroomInfoUI.D = e2Var.J0().size();
        }
        chatroomInfoUI.k7();
        chatroomInfoUI.n7();
        chatroomInfoUI.o7();
        chatroomInfoUI.r7();
    }
}
