package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class u3 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ManageChatroomUI f61552d;

    public u3(ManageChatroomUI manageChatroomUI) {
        this.f61552d = manageChatroomUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ManageChatroomUI manageChatroomUI = this.f61552d;
        g4Var.d(1, manageChatroomUI.getResources().getColor(R.color.f36314a31), manageChatroomUI.getString(R.string.ayb));
    }
}
