package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class x3 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ManageChatroomUI f61615d;

    public x3(ManageChatroomUI manageChatroomUI) {
        this.f61615d = manageChatroomUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ManageChatroomUI manageChatroomUI = this.f61615d;
        g4Var.d(0, manageChatroomUI.getResources().getColor(R.color.f36315a32), manageChatroomUI.getString(R.string.bq_));
    }
}
