package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomStillNotifyMessageManagerUI f61385d;

    public m7(RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI) {
        this.f61385d = roomStillNotifyMessageManagerUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI = this.f61385d;
        g4Var.d(0, roomStillNotifyMessageManagerUI.getContext().getResources().getColor(R.color.f35373ac), roomStillNotifyMessageManagerUI.getContext().getString(R.string.lnt));
    }
}
