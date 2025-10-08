package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class u1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f61549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f61550e;

    public u1(v1 v1Var, com.tencent.mm.storage.d3 d3Var) {
        this.f61550e = v1Var;
        this.f61549d = d3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        w1 w1Var = this.f61550e.f61570d;
        DelChatroomMemberUI delChatroomMemberUI = w1Var.f61593e;
        if (delChatroomMemberUI.f60808o == 1) {
            DelChatroomMemberUI.L6(delChatroomMemberUI, delChatroomMemberUI.f60813t, delChatroomMemberUI.f60809p, delChatroomMemberUI.f60805i, w1Var.getCount(), 1, 1, this.f61549d.h1());
        }
    }
}
