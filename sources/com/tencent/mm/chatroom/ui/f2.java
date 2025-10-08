package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class f2 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupAdminManagerUI f61227d;

    public f2(GroupAdminManagerUI groupAdminManagerUI) {
        this.f61227d = groupAdminManagerUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        int i16 = GroupAdminManagerUI.f60814r;
        GroupAdminManagerUI groupAdminManagerUI = this.f61227d;
        g4Var.d(0, groupAdminManagerUI.getContext().getResources().getColor(R.color.f35373ac), groupAdminManagerUI.getContext().getString(R.string.lnq));
    }
}
