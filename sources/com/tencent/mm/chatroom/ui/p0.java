package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class p0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f61446d;

    public p0(ChatroomInfoUI chatroomInfoUI, com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f61446d = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f61446d.a();
    }
}
