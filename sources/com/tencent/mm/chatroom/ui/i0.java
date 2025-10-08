package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class i0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61287d;

    public i0(ChatroomInfoUI chatroomInfoUI) {
        this.f61287d = chatroomInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        ChatroomInfoUI chatroomInfoUI = this.f61287d;
        g0Var.c(14553, 4, 4, chatroomInfoUI.B);
        chatroomInfoUI.P = true;
        if (chatroomInfoUI.I) {
            chatroomInfoUI.finish();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", chatroomInfoUI.f60769n.h1());
        intent.addFlags(67108864);
        oq4.l.u(chatroomInfoUI, ".ui.chatting.ChattingUI", intent, null);
    }
}
