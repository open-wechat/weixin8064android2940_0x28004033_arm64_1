package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class s2 implements DialogInterface.OnClickListener {
    public s2(GroupToolsManagereUI groupToolsManagereUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsManagereUI", "back_dialot cancel", null);
    }
}
