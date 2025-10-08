package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class k0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61327d;

    public k0(ChatroomInfoUI chatroomInfoUI) {
        this.f61327d = chatroomInfoUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f61327d.P = true;
    }
}
