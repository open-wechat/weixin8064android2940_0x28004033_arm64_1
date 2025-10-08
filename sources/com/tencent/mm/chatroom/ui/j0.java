package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class j0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61307e;

    public j0(ChatroomInfoUI chatroomInfoUI, String str) {
        this.f61307e = chatroomInfoUI;
        this.f61306d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        ChatroomInfoUI chatroomInfoUI = this.f61307e;
        g0Var.c(14553, 4, 3, chatroomInfoUI.B);
        chatroomInfoUI.i7();
        chatroomInfoUI.P = false;
        chatroomInfoUI.W6(chatroomInfoUI.B, this.f61306d);
    }
}
