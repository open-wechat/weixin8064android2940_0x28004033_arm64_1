package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class n9 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f61418d;

    public n9(SeeRoomMemberUI seeRoomMemberUI, com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f61418d = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f61418d.a();
    }
}
