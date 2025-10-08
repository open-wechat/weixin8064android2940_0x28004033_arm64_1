package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61496d;

    public r0(ChatroomInfoUI chatroomInfoUI) {
        this.f61496d = chatroomInfoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatroomInfoUI chatroomInfoUI = this.f61496d;
        if (chatroomInfoUI.f60767i != null) {
            chatroomInfoUI.W = chatroomInfoUI.getListView().getTranscriptMode();
            chatroomInfoUI.getListView().setTranscriptMode(2);
            ((com.tencent.mm.ui.base.preference.h0) chatroomInfoUI.f60767i).notifyDataSetChanged();
            com.tencent.mm.sdk.platformtools.e4 e4Var = chatroomInfoUI.V;
            if (e4Var != null) {
                e4Var.d();
            }
            com.tencent.mm.sdk.platformtools.e4 e4Var2 = new com.tencent.mm.sdk.platformtools.e4(new s0(chatroomInfoUI, "room_notify_new_msg"), true);
            chatroomInfoUI.V = e4Var2;
            e4Var2.c(5L, 5L);
        }
        chatroomInfoUI.K = true;
    }
}
