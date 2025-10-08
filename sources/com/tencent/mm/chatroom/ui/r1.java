package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class r1 implements DialogInterface.OnClickListener {
    public r1(s1 s1Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.RoomOpLogResult", "dealDelChatroomMemberImp click i know", null);
    }
}
