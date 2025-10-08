package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class r2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GroupToolsManagereUI f61497d;

    public r2(GroupToolsManagereUI groupToolsManagereUI) {
        this.f61497d = groupToolsManagereUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsManagereUI", "back_dialot ok", null);
        GroupToolsManagereUI groupToolsManagereUI = this.f61497d;
        km.m0.a(groupToolsManagereUI.f60837s, 2, groupToolsManagereUI.f60839u, groupToolsManagereUI.f60835q.f346926t.size());
        groupToolsManagereUI.finish();
    }
}
