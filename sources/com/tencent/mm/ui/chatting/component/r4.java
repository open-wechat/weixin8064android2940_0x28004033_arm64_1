package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class r4 implements DialogInterface.OnClickListener {
    public r4(l4 l4Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingMoreBtnBarHelper", "MENU_ID_SEND_NORMAL onCancel", null);
    }
}
