package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class u implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61546d;

    public u(ChatroomInfoUI chatroomInfoUI) {
        this.f61546d = chatroomInfoUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ChatroomInfoUI chatroomInfoUI = this.f61546d;
        g4Var.d(0, chatroomInfoUI.getResources().getColor(R.color.f36315a32), chatroomInfoUI.getString(R.string.f46478x1));
    }
}
