package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class p implements DialogInterface.OnCancelListener {
    public p(ChatroomInfoUI chatroomInfoUI) {
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ChatroomInfoUI.Y = true;
    }
}
