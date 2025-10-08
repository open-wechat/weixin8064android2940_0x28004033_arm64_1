package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class a7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomSpecialFollowMemberManagerUI f61092d;

    public a7(RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI) {
        this.f61092d = roomSpecialFollowMemberManagerUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI = this.f61092d;
        g4Var.d(0, roomSpecialFollowMemberManagerUI.getContext().getResources().getColor(R.color.f35373ac), roomSpecialFollowMemberManagerUI.getContext().getString(R.string.lnt));
    }
}
